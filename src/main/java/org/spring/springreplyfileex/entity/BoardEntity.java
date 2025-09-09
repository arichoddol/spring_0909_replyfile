package org.spring.springreplyfileex.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import org.spring.springreplyfileex.dto.BoardDto;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@ToString
@Getter
@Setter
@Builder
@Entity
@Table(name = "jpa_board_tb1")
public class BoardEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "board_id")
    public Long id;

    @Column(nullable = false)
    private String title;

    @Column(nullable = false, length = 500)
    private String content;

    @Column(nullable = false)
    private String writer;

    @Column(columnDefinition = "integer default 0", nullable = false)
    private int hit;

    @Column(nullable = false)
    private String boardPw;

    @Column(nullable = true, columnDefinition = "int default 0")
    private int reviewCount;  // 댓글 수

    @Column(nullable = false)
    private int attachFile;   // 파일 유무 (0, 1)

    @CreationTimestamp
    @Column(updatable = false)
    private LocalDateTime createTime;

    @UpdateTimestamp
    @Column(insertable = false)
    private LocalDateTime updateTime;


    // 1:N
    @OneToMany(mappedBy = "boardEntity", fetch = FetchType.LAZY,
                cascade = CascadeType.REMOVE, orphanRemoval = true)
    private List<ReplyEntity> replyEntityList = new ArrayList<>();

    // 1:N
    @OneToMany(mappedBy = "boardEntity", fetch = FetchType.LAZY,
                cascade = CascadeType.REMOVE, orphanRemoval = true)
    private List<FileEntity> fileEntities = new ArrayList<>();


    public static BoardEntity toInsertBoardEntity(BoardDto bdt) {
        BoardEntity bet = new BoardEntity();

        bet.setTitle(bdt.getTitle());
        bet.setContent(bdt.getContent());
        bet.setHit(bdt.getHit());
        bet.setWriter(bdt.getWriter());
        bet.setBoardPw(bdt.getBoardPw());
        bet.setAttachFile(0); // 파일 없음
        bet.setReviewCount(0);

        return  bet;
    }

    public static BoardEntity toBoardFileEntity(BoardDto bdt) {
        BoardEntity bet = new BoardEntity();

        bet.setTitle(bdt.getTitle());
        bet.setContent(bdt.getContent());
        bet.setHit(bdt.getHit());
        bet.setWriter(bdt.getWriter());
        bet.setBoardPw(bdt.getBoardPw());
        bet.setAttachFile(1);
        bet.setReviewCount(0);

        return bet;
    }



}
