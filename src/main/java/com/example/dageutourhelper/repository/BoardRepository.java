package com.example.dageutourhelper.repository;

import com.example.dageutourhelper.domain.Board;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BoardRepository extends JpaRepository<Board,Long> {

    @Query(value = "select b from Board b order by b.id desc")
    List<Board> findAll2();

    @Query(value = "select b from Board b where b.member.id= :memberId")
    List<Board> myBoards(Long memberId);

}
