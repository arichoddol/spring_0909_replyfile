package org.spring.springreplyfileex.service;

import org.spring.springreplyfileex.dto.ReplyDto;

import java.util.List;

public interface ReplyService {

    Long insertReplyDo(ReplyDto replyDto);
    List<ReplyDto> replyDtoListDo(Long boardId);
}
