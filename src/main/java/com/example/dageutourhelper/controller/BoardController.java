package com.example.dageutourhelper.controller;

import com.example.dageutourhelper.domain.Board;
import com.example.dageutourhelper.domain.Comment;
import com.example.dageutourhelper.domain.Heart;
import com.example.dageutourhelper.domain.Member;
import com.example.dageutourhelper.domain.dto.BoardDto;
import com.example.dageutourhelper.domain.dto.CommentDto;
import com.example.dageutourhelper.domain.dto.FileDto;
import com.example.dageutourhelper.repository.BoardRepository;
import com.example.dageutourhelper.repository.CommentRepository;
import com.example.dageutourhelper.repository.HeartRepository;
import com.example.dageutourhelper.repository.MemberRepository;
import com.example.dageutourhelper.service.BoardService;
import com.example.dageutourhelper.service.CommentService;
import com.example.dageutourhelper.service.FileService;
import com.example.dageutourhelper.service.HeartService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.util.CollectionUtils;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.PrintWriter;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Controller
@Slf4j
@RequiredArgsConstructor
public class BoardController {

    private final BoardService boardService;
    private final BoardRepository boardRepository;
    private final CommentRepository commentRepository;
    private final CommentService commentService;
    private final MemberRepository memberRepository;
    private final FileService fileService;
    private final HeartService heartService;
    private final HeartRepository heartRepository;
    @Value("${custom.path}")
    private String uploadDir;


    @RequestMapping("/board")
    public String board(Model model) {

        model.addAttribute("boardList", boardService.descBoardList());
        model.addAttribute("files", fileService.findAll());
        model.addAttribute("commentList", commentRepository.findAll());

        return "/board/board";
    }

    /* write Board */
    @GetMapping("/writeBoard")
    public String writeBoard(HttpServletResponse response,
                             HttpServletRequest request) {
        Member member = (Member) request.getSession().getAttribute("memberInfo");

        if (member == null) {
            log.info(">>> 로그인 후 이용해 주세요. <<<");
            try {
                response.setContentType("text/html; charset=utf-8");
                PrintWriter w = response.getWriter();
                w.write("<script>alert('" + "로그인 후 이용해 주세요." + "');history.go(-1);</script>");
                w.flush();
                w.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
            return "redirect:/";
        }

        return "board/writeBoard";
    }

    /* write board post */
    @PostMapping("/boardWrite")
    public @ResponseBody String write(@RequestPart("json") @Validated BoardDto form,
                                      @RequestPart(value = "file", required = false) List<MultipartFile> uploadFile,
                                      HttpServletRequest request) throws Exception {
        try {
            Member member = (Member) request.getSession().getAttribute("memberInfo");
            Member member1 = memberRepository.findByName(member.getName()).orElseThrow();
            if (form.getContent().equals("")) {
                return "0";

            } else {
                Board board = Board.builder()
                        .content(form.getContent())
                        .createAt(LocalDateTime.now())
                        .member(member1)
                        .hit(0)
                        .build();

                if (CollectionUtils.isEmpty(uploadFile)) {
                    boardService.savePost(board);

                    return "9";
                }
                boardService.savePost(board);

                //업로드 파일이 있으면 파일저장하고 끝
                for (MultipartFile multipartFile : uploadFile) {
                    String originalFileName = multipartFile.getOriginalFilename();
                    String saveFileName = createSaveFileName(multipartFile.getOriginalFilename());
                    // 서버에 파일 저장
                    java.nio.file.Path directory = java.nio.file.Path.of(uploadDir).toAbsolutePath();
                    java.nio.file.Files.createDirectories(directory);
                    multipartFile.transferTo(directory.resolve(saveFileName));
                    log.info("file.getOriginalFilename = {}", multipartFile.getOriginalFilename());
                    log.info("fullPath = {}", saveFileName);

                    // DB에 정보 저장
                    String contentType = multipartFile.getContentType();

                    FileDto fileDto = FileDto.builder()
                            .originFileName(originalFileName)
                            .fullPath("/uploads/" + saveFileName)
                            .saveFileName(saveFileName)
                            .contentType(contentType)
                            .boardId(board)
                            .createAt(LocalDateTime.now())
                            .build();

                    fileService.save(fileDto);
                }
                return "9";
            }


        } catch (Exception e) {
            return e.getMessage();
        }
    }

    /* board heart fn */
    @PostMapping("/heart")
    public String hitBoard(
            @RequestBody @Validated BoardDto boardDto,
            HttpServletRequest request,Model model) throws Exception {

        Member member = (Member) request.getSession().getAttribute("memberInfo");

        try {
            if (member == null) {
                return "0"; // 로그인 안한거
            } else {
                heartService.heart(member.getId(), boardDto.getBoardId());

                model.addAttribute("boardList", boardService.descBoardList());
                model.addAttribute("files", fileService.findAll());
                model.addAttribute("commentList", commentRepository.findAll());

            }
            return "board/board :: #boardListContainer";
        } catch (Exception e) {
            return e.getMessage();
        }

    }

    /* heart check */
    @GetMapping("/checkHeart")
    @ResponseBody
    public List<Long> checkHeart(HttpServletRequest request) {
        try {
            Member member = (Member) request.getSession().getAttribute("memberInfo");

            if (member != null) {
                List<Long> list = new ArrayList<>();
                List<Board> boardList = boardRepository.findAll();
                boardList.forEach(e -> {
                    Optional<Heart> heart = heartRepository.findByMemberAndBoard(member.getId(), e.getId());
                    if (heart.isPresent()) {
                        list.add(e.getId());
                    }

                });
                return list;
            } else {
                return null;
            }

        } catch (Exception e) {
            return null;
        }


    }

    /* board delete */
    @GetMapping("/board/delete")
    public String deleteBoard(Long id) {
        log.info("delete board = {}", id);
        boardRepository.deleteById(id);
        return "redirect:/board";
    }

    /* board comment */
    @PostMapping("/comment")
    public @ResponseBody String writeComment(@RequestBody @Validated CommentDto commentDto,
                                             HttpServletRequest request) {
        try {
            Member member = (Member) request.getSession().getAttribute("memberInfo");
            if (member == null) {
                log.info("댓글 작성은 로그인이 필요합니다.");
                return "0";
            }
            Board board = boardService.findBoardOne(commentDto.getBoardId());

            Comment comment = Comment.builder()
                    .content(commentDto.getContent())
                    .member(member)
                    .board(board)
                    .creatAt(LocalDateTime.now())
                    .build();

            commentRepository.save(comment);
            return "9";

        } catch (Exception e) {
            return e.getMessage();
        }

    }

    /* 댓글 삭제 */
    @GetMapping("/deleteComment")
    public String deleteComment(Long id) {
        commentRepository.deleteById(id);
        return "redirect:/board";
    }

    /* 내가 쓴 글 조회 */
    @GetMapping("/myBoards")
    public String myBoard(HttpServletRequest request, Model model) {
        try {
            Member member = (Member) request.getSession().getAttribute("memberInfo");
            if (member == null) {
                log.info("no login");
                return null;
            }
            log.info("myboard login");
            Long memberId = member.getId();
            List<Board> boards = boardRepository.myBoards(memberId);
            model.addAttribute("files", fileService.findAll());
            model.addAttribute("commentList", commentRepository.findAll());
            model.addAttribute("boardList", boards);
            return "board/board :: #boardListContainer";

        } catch (Exception e) {
            return e.getMessage();
        }
    }

    /* 좋아요 누른 게시글 조회 */
    @GetMapping("/myLikeBoards")
    public String myLikeBoards(HttpServletRequest request, Model model) {
        try {
            Member member = (Member) request.getSession().getAttribute("memberInfo");
            if (member == null) {
                log.info("no login");
                return null;
            }
            log.info("myboard login");
            Long memberId = member.getId();
            List<Heart> hearts = heartService.checkHeart(memberId);
            List<Board> list = new ArrayList<>();
            hearts.forEach(h -> {
                list.add(boardService.findBoardOne(h.getBoard().getId()));
            });


            model.addAttribute("boardList", list);
            model.addAttribute("files", fileService.findAll());
            model.addAttribute("commentList", commentRepository.findAll());
            return "board/board :: #boardListContainer";

        } catch (Exception e) {
            return e.getMessage();
        }
    }

    /* 페이지 새로고침 for thymeleaf, ajax */
    @GetMapping("/reloadList")
    public String heartCnt(Model model) {
        try {
            model.addAttribute("boardList", boardService.descBoardList());
            model.addAttribute("files", fileService.findAll());
            model.addAttribute("commentList", commentRepository.findAll());
            return "board/board :: #boardListContainer";
        } catch (Exception e) {
            return e.getMessage();
        }
    }

    /* 복사한 게시글 주소 */
    @GetMapping("/boardView/{boardId}")
    public String boardDetail(Model model, @PathVariable("boardId") Long boardId) {

        model.addAttribute("board", boardService.findBoardOne(boardId));
        model.addAttribute("files", fileService.findAll());
        model.addAttribute("commentList", commentRepository.findAll());

        return "board/viewBoard";
    }

    /* ====================
     *      파일 저장 관련
     * ==================== */

    // - 사용자들이 올리는 파일 이름이 같을 수 있으므로, 자체적으로 랜덤 이름을 만들어 사용한다
    private String createSaveFileName(String originalFilename) {
        String ext = extractExt(originalFilename);
        String uuid = UUID.randomUUID().toString();
        return uuid + "." + ext;
    }

    // 확장자명 구하기
    private String extractExt(String originalFilename) {
        int pos = originalFilename.lastIndexOf(".");
        return originalFilename.substring(pos + 1);
    }




}
