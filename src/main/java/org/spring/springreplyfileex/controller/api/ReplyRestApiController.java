package org.spring.springreplyfileex.controller.api;

import lombok.RequiredArgsConstructor;
import org.spring.springreplyfileex.dto.BoardDto;
import org.spring.springreplyfileex.dto.ReplyDto;
import org.spring.springreplyfileex.service.BoardService;
import org.spring.springreplyfileex.service.ReplyService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class ReplyRestApiController {

    private final ReplyService replyService;
    private final BoardService boardService;

    @PostMapping("/reply/write")
    public ResponseEntity<Map<String, Object>> replyWrite(@RequestBody ReplyDto replyDto) {
        Map<String, Object> map = new HashMap<>();
        replyService.insertReplyDo(replyDto);

        BoardDto boardDto = boardService.boardDetail(replyDto.getBoard_id());
        System.out.println(boardDto);

        int replyCount = boardService.replyCount(boardDto.getId());
        boardDto.setReviewCount(replyCount);

        map.put("board", boardDto);
        System.out.println(map);
        return new ResponseEntity<>(map, HttpStatus.OK);
    }

    @GetMapping("/reply/replyList/{id}")
    public ResponseEntity<Map<String, Object>> replyWrite(@PathVariable("id") Long id) {
        Map<String, Object> map = new HashMap<>();

        List<ReplyDto> replyList = replyService.replyDtoListDo(id);
        map.put("replyList", replyList);
        return new ResponseEntity<>(map, HttpStatus.OK);
    }


}
