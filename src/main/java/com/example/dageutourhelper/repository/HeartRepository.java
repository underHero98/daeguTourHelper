package com.example.dageutourhelper.repository;

import com.example.dageutourhelper.domain.Heart;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface HeartRepository extends JpaRepository<Heart, Long> {

    @Query(value = "select h from Heart h where h.member.id= :memberId and h.board.id= :boardId")
    Optional<Heart> findByMemberAndBoard(Long memberId, Long boardId);

    @Query(value = "select h from Heart h where h.member.id= :memberId")
    List<Heart> checkHeart(Long memberId);
}
