package com.example.dageutourhelper.service;

import com.example.dageutourhelper.domain.Board;
import com.example.dageutourhelper.repository.BoardRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@RequiredArgsConstructor
@Service
public class BoardService {

    private final BoardRepository boardRepository;

    @Transactional
    public Long savePost(Board board) throws Exception {
        boardRepository.save(board);
        return board.getId();
    }


    public List<Board> descBoardList() {
        return boardRepository.findAll2();
    }

    public void delete(Long boardId) {
        boardRepository.deleteById(boardId);
    }

    public Board findBoardOne(Long boardId) {
        return boardRepository.findById(boardId).get();
    }

}
