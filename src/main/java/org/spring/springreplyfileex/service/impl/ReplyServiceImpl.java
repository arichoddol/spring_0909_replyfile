package org.spring.springreplyfileex.service.impl;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.spring.springreplyfileex.dto.ReplyDto;
import org.spring.springreplyfileex.entity.BoardEntity;
import org.spring.springreplyfileex.entity.ReplyEntity;
import org.spring.springreplyfileex.repository.BoardRepository;
import org.spring.springreplyfileex.repository.FileRepository;
import org.spring.springreplyfileex.repository.ReplyRepository;
import org.spring.springreplyfileex.service.ReplyService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class ReplyServiceImpl implements ReplyService {

    private final BoardRepository boardRepository;
    private final FileRepository fileRepository;
    private final ReplyRepository replyRepository;

    @Override
    public Long insertReplyDo(ReplyDto replyDto) {
        Optional<BoardEntity> optionalReplyEntity
                = boardRepository.findById(replyDto.getBoard_id());

        if (optionalReplyEntity.isPresent()) {
            BoardEntity boardEntity = optionalReplyEntity.get();

            ReplyEntity replyEntity =
                    ReplyEntity.toReplyEntity(replyDto, boardEntity);
            return replyRepository.save(replyEntity).getId();
        }
        return null;
        /*
        BoardEntity boardEntity = boardRepository.findById(replyDto.getBoard_id()).orElseThrow(IllegalArgumentException::new);
        ReplyEntity replyEntity1 = ReplyEntity.toReplyEntity(replyDto, boardEntity);
        ReplyEntity replyEntity = replyRepository.save(ReplyEntity.toReplyEntity(replyDto, boardEntity));
        return replyRepository.save(ReplyEntity.toReplyEntity(replyDto, boardEntity)).getId();
        */
    }

    @Override
    public List<ReplyDto> replyDtoListDo(Long boardId) {
        BoardEntity boardEntity = boardRepository.findById(boardId)
                .orElseThrow(IllegalArgumentException::new);

        List<ReplyEntity> replyEntityList = replyRepository.findAllByBoardEntityOrderByIdDesc(boardEntity);

        List<ReplyDto> replyDtoList = new ArrayList<>();
        for (ReplyEntity replyEntity : replyEntityList) {
//            ReplyDto replyDto = ReplyDto.toReplyDto(replyEntity, boardId);
            ReplyDto replyDto = ReplyDto.toReplyDto2(replyEntity);
            replyDtoList.add(replyDto);
        }
        return replyDtoList;

        /*
        return replyRepository.findAllByBoardEntityOrderByIdDesc(boardEntity).stream()
                .map(entity -> ReplyDto.toReplyDto(entity, boardId))
                .collect(Collectors.toList());
        */
    }
}
