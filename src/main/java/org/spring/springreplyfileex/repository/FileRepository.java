package org.spring.springreplyfileex.repository;

import org.spring.springreplyfileex.entity.BoardEntity;
import org.spring.springreplyfileex.entity.FileEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface FileRepository extends JpaRepository<FileEntity, Long> {
    Optional<FileEntity> findByBoardEntity(BoardEntity boardEntity);
}
