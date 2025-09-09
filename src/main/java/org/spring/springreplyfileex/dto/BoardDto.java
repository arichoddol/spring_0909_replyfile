package org.spring.springreplyfileex.dto;

import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import org.spring.springreplyfileex.entity.BoardEntity;
import org.springframework.web.multipart.MultipartFile;

import java.awt.*;
import java.time.LocalDateTime;

@AllArgsConstructor
@NoArgsConstructor
@ToString
@Getter
@Setter
public class BoardDto {

    public Long id;

    @NotEmpty(message = "제목 입력")
//    @NotBlank(message = "Null")
    private String title;

    @NotEmpty(message = "내용 입력")
    @Size(min = 5, max = 250)
    private String content;

    @NotEmpty(message = "작성자 입력")
    private String writer;

    private int hit;

    @NotEmpty(message = "비밀번호 입력")
    private String boardPw;

    private int reviewCount;  // 댓글 수
    private int attachFile;   // 파일 유무 (0, 1)

    private MultipartFile boardFile; // form에서 파일 이미지

    private String oldFileName;
    private String newFileName;

    private LocalDateTime createTime;
    private LocalDateTime updateTime;

    public static BoardDto toBoardDto(BoardEntity bet) {
        BoardDto bdt = new BoardDto();

        bdt.setId(bet.getId());
        bdt.setTitle(bet.getTitle());
        bdt.setContent(bet.getContent());
        bdt.setWriter(bet.getWriter());
        bdt.setHit(bet.getHit());
        bdt.setBoardPw(bet.getBoardPw());
        bdt.setReviewCount(bet.getReviewCount());

        if (bet.getAttachFile()==0) {
            bdt.setAttachFile(bet.getAttachFile());
        } else {
            // 파일이 있을 경우
            bdt.setAttachFile(bet.getAttachFile());
            // 원래 파일 이름 가져옴 - DB에서 파일의 원래 이름 가져오는 법
            bdt.setOldFileName(bet.getFileEntities().get(0).getOldFileName());
            // 새파일 이름(DB 저장 이름) 가져옴 - DB에서 파일의 새파일 이름 가져오는 법
            bdt.setNewFileName(bet.getFileEntities().get(0).getNewFileName());
        }

        bdt.setCreateTime(bet.getCreateTime());
        bdt.setUpdateTime(bet.getUpdateTime());

        return bdt;
    }
}
