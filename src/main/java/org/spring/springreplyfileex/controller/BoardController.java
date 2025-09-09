package org.spring.springreplyfileex.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.spring.springreplyfileex.dto.BoardDto;
import org.spring.springreplyfileex.dto.ReplyDto;
import org.spring.springreplyfileex.repository.FileRepository;
import org.spring.springreplyfileex.service.BoardService;
import org.spring.springreplyfileex.service.ReplyService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.io.IOException;
import java.util.List;

@Controller
@RequiredArgsConstructor
@RequestMapping("/board")
public class BoardController {

    private final BoardService boardService;
    private final ReplyService replyService;
    private final FileRepository fileRepository;

    @GetMapping("/write")
    public String write(Model model) {

        model.addAttribute("boardDto", new BoardDto());
        return "boardWrite";
    }

    @PostMapping("/write")
    public String writeOk(@Valid BoardDto boardDto,
                          BindingResult bindingResult) throws IOException {
        if (bindingResult.hasErrors()) {
            return "boardWrite";
        }
        boardService.insertBoard(boardDto);

        return "redirect:/board/boardList";
    }

    @GetMapping("/boardList")
    public String boardList(Model model) {

        List<BoardDto> boardDtoList = boardService.boardList();

        model.addAttribute("boardDtoList", boardDtoList);

        return "boardList";
    }

    @GetMapping("/detail/{id}")
    public String boardDetail(@PathVariable("id") Long id, Model model) {
        boardService.upHitDo(id);

        BoardDto boardDto = boardService.findByBoard(id);

        if (boardDto==null) {
            return "redirect:/board/write";
        }

        model.addAttribute("board", boardDto);

        List<ReplyDto> replyDtoList = replyService.replyDtoListDo(id);
        model.addAttribute("replyDtoList", replyDtoList);
        model.addAttribute("replyCount", replyDtoList.size());

        return "boardDetail";
    }

    @GetMapping("/delete/{id}")
    public String deleteBoard(@PathVariable("id") Long id) {
        boardService.deleteBoard(id);

        return "redirect:/board/boardList";
    }
}


