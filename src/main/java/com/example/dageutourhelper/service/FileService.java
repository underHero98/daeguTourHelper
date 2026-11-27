package com.example.dageutourhelper.service;

import com.example.dageutourhelper.domain.Board;
import com.example.dageutourhelper.domain.File;
import com.example.dageutourhelper.domain.dto.FileDto;
import com.example.dageutourhelper.repository.FileRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class FileService {

    private final FileRepository fileRepository;

    @Transactional
    public Long save(FileDto fileDto) throws Exception {

        return fileRepository.save(fileDto.toEntity()).getId();
    }

    public List<File> find(Board board) {
        return fileRepository.findByBoard(board);
    }

    public List<File> findAll() {
        return fileRepository.findAll();
    }

}
