package org.spring.springreplyfileex.entity;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import org.spring.springreplyfileex.dto.ReplyDto;

import java.time.LocalDateTime;

@AllArgsConstructor
@NoArgsConstructor
@ToString
@Getter
@Setter
@Builder
@Entity
@Table(name = "jpa_reply_tb1")
public class ReplyEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "reply_id")
    public Long id;

    @Column(nullable = false)
    public String replyWriter;

    @Column(nullable = false, length = 500)
    public String replyContent;

    @CreationTimestamp
    @Column(updatable = false)
    private LocalDateTime createTime;

    @UpdateTimestamp
    @Column(insertable = false)
    private LocalDateTime updateTime;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "board_id")
    private BoardEntity boardEntity;

    // 댓글 작성
    // Dto -> Entity

    public static ReplyEntity toReplyEntity(ReplyDto rdt,
                                            BoardEntity bet) {
        ReplyEntity ret = new ReplyEntity();

        ret.setReplyWriter(rdt.getReplyWriter());
        ret.setReplyContent(rdt.getReplyContent());
        ret.setBoardEntity(bet);

        return ret;
    }
}
