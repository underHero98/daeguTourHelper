package com.example.dageutourhelper.repository;

import com.example.dageutourhelper.domain.Board;
import com.example.dageutourhelper.domain.File;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FileRepository extends JpaRepository<File, Long> {


    List<File> findByBoard(Board board);

}
