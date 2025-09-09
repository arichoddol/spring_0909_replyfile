package org.spring.springreplyfileex.service;

import org.spring.springreplyfileex.dto.BoardDto;

import java.io.IOException;
import java.util.List;

public interface BoardService {

    void insertBoard(BoardDto boardDto) throws IOException;

    List<BoardDto> boardList();

    List<BoardDto> boardList2();

    BoardDto findByBoard(Long id);

    void upHitDo(Long id);

    void deleteBoard(Long id);

    int replyCount(Long id);

    BoardDto boardDetail(Long boardId);
}
