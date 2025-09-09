package org.spring.springreplyfileex.controller;

import lombok.RequiredArgsConstructor;
import org.spring.springreplyfileex.dto.ReplyDto;
import org.spring.springreplyfileex.service.ReplyService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/reply")
@RequiredArgsConstructor
public class ReplyController {

    private final ReplyService replyService;

    @PostMapping("/replyWrite")
    public String replyWrite1(@ModelAttribute ReplyDto replyDto, Model model) {
        Long result = replyService.insertReplyDo(replyDto);

        if (result != null) {
            return "redirect:/board/detail/" + replyDto.getBoard_id();
        }
        return "redirect:/board/boardList";
    }

    @PostMapping("/replyWrite2")
    public String replyWrite2(@ModelAttribute ReplyDto replyDto, Model model) {
        Long result = replyService.insertReplyDo(replyDto);

        if (result != null) {
            return "redirect:/board/detail/" + replyDto.getBoard_id();
        }
        return "redirect:/board/boardList";
    }

//    @PostMapping("/delete/{id}")
//    public String delete() {
//
//    }
}
