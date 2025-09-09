package org.spring.springreplyfileex.dto;

import lombok.*;
import org.spring.springreplyfileex.entity.BoardEntity;
import org.spring.springreplyfileex.entity.ReplyEntity;

import java.time.LocalDateTime;

@AllArgsConstructor
@NoArgsConstructor
@ToString
@Getter
@Setter
public class ReplyDto {

    public Long id;

    public String replyWriter;

    public String replyContent ;

    public Long board_id;

    private BoardEntity boardEntity;

    private LocalDateTime createTime;
    private LocalDateTime updateTime;


    // 댓글 조회
    // 게시글에 연결된 댓글
    public static ReplyDto toReplyDto(ReplyEntity ret,
                                      Long boardId) {
        ReplyDto rdt = new ReplyDto();

        rdt.setId(ret.getId());
        rdt.setReplyWriter(ret.getReplyWriter());
        rdt.setReplyContent(ret.getReplyContent());
        rdt.setCreateTime(ret.getCreateTime());
        rdt.setBoard_id(boardId);

        return rdt;
    }

    public static ReplyDto toReplyDto2(ReplyEntity ret) {
        ReplyDto rdt = new ReplyDto();

        rdt.setId(ret.getId());
        rdt.setReplyWriter(ret.getReplyWriter());
        rdt.setReplyContent(ret.getReplyContent());
        rdt.setCreateTime(ret.getCreateTime());
        rdt.setBoardEntity(ret.getBoardEntity());

        return rdt;
    }
 }
