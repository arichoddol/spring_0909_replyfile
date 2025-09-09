package org.spring.springreplyfileex.repository;

import org.spring.springreplyfileex.entity.BoardEntity;
import org.spring.springreplyfileex.entity.ReplyEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ReplyRepository extends JpaRepository<ReplyEntity, Long> {
    List<ReplyEntity> findAllByBoardEntityOrderByIdDesc(BoardEntity boardEntity);
}
