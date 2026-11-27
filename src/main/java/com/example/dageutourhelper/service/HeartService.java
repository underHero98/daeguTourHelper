package com.example.dageutourhelper.service;


import com.example.dageutourhelper.domain.Board;
import com.example.dageutourhelper.domain.Heart;
import com.example.dageutourhelper.domain.Member;
import com.example.dageutourhelper.repository.BoardRepository;
import com.example.dageutourhelper.repository.HeartRepository;
import com.example.dageutourhelper.repository.MemberRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Slf4j
@Service
@RequiredArgsConstructor
public class HeartService {

    private final HeartRepository heartRepository;
    private final MemberRepository memberRepository;
    private final BoardRepository boardRepository;

    public void heart(Long memberId, Long boardId) {

        try {
            Member member = memberRepository.findById(memberId).orElseThrow();
            Board board = boardRepository.findById(boardId).orElseThrow();

            Optional<Heart> heart = heartRepository.findByMemberAndBoard(member.getId(), board.getId());

            if (!heart.isPresent()) {
                Heart heartBuild = Heart.builder()
                        .member(member)
                        .board(board)
                        .build();
                heartRepository.save(heartBuild);
                board.setHit(board.getHit() + 1);
                log.info("hit + 1 !!!!!!!");
            } else {
                board.setHit(board.getHit() - 1);
                heartRepository.deleteById(heart.get().getId());
                log.info("hit - 1 !!!!!!!");
            }

            boardRepository.save(board);

        } catch (Exception e) {
            new Exception();
        }

    }

    public List<Heart> checkHeart(Long memberId){
        return heartRepository.checkHeart(memberId);
    }


}
