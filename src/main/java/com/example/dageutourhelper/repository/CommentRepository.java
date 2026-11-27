package com.example.dageutourhelper.repository;

import com.example.dageutourhelper.domain.Board;
import com.example.dageutourhelper.domain.Comment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CommentRepository extends JpaRepository<Comment, Long> {

}
