package org.spring.springreplyfileex.repository;

import org.spring.springreplyfileex.entity.BoardEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface BoardRepository extends JpaRepository<BoardEntity, Long> {

    @Modifying
    @Query(value = "update BoardEntity b set b.hit=b.hit+1 where b.id=:id")
    void updateHit(@Param("id") Long id);

    @Query(value = "select count(*) from jpa_board_tb1 j1 inner join jpa_reply_tb1 j2" +
            " on j1.board_id = j2.board_id " +
            " where j1.board_id=:id", nativeQuery = true)
    int findByReplyCount(@Param("id") Long id);


}
