package org.spring.springreplyfileex.service.impl;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.spring.springreplyfileex.dto.BoardDto;
import org.spring.springreplyfileex.entity.BoardEntity;
import org.spring.springreplyfileex.entity.FileEntity;
import org.spring.springreplyfileex.repository.BoardRepository;
import org.spring.springreplyfileex.repository.FileRepository;
import org.spring.springreplyfileex.service.BoardService;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class BoardServiceImpl implements BoardService {

    private final BoardRepository boardRepository;
    private final FileRepository fileRepository;

    @Override
    public void insertBoard(BoardDto boardDto) throws IOException {
        if (boardDto.getBoardFile().isEmpty()) {
            BoardEntity boardEntity = BoardEntity.toInsertBoardEntity(boardDto);
            boardRepository.save(boardEntity);
        } else {
            MultipartFile boardFile = boardDto.getBoardFile();
            String oldFileName = boardFile.getOriginalFilename();
            UUID uuid = UUID.randomUUID();
            String newFileName = uuid + "-" + oldFileName;
            String filePath = "E:/full/upload/" + newFileName;

            boardFile.transferTo(new File(filePath));

            BoardEntity boardEntity = BoardEntity.toBoardFileEntity(boardDto);
            BoardEntity boardEntity1 = boardRepository.save(boardEntity);

            FileEntity fileEntity = FileEntity.toFileEntity(boardEntity1, oldFileName, newFileName);
            fileRepository.save(fileEntity);
        }

    }

    @Override
    public List<BoardDto> boardList() {
        List<BoardDto> boardDtoList = new ArrayList<>();

        List<BoardEntity> boardEntityList = boardRepository.findAll();
        for (BoardEntity boardEntity : boardEntityList) {
            boardEntity.setReviewCount(boardRepository.findByReplyCount(boardEntity.getId()));

            boardDtoList.add(BoardDto.toBoardDto(boardEntity));
        }
        return boardDtoList;
    }

    @Override
    public List<BoardDto> boardList2() {
        return boardRepository.findAll().stream()
                .map(entity -> {
                    entity.setReviewCount(boardRepository.findByReplyCount(entity.getId()));
                    return BoardDto.toBoardDto(entity);
                })
                .collect(Collectors.toList());
    }

    @Override
    public BoardDto findByBoard(Long id) {
        return BoardDto.toBoardDto(boardRepository.findById(id)
                .orElseThrow(IllegalArgumentException::new));
    }

    @Override
    public void upHitDo(Long id) {
        boardRepository.updateHit(id);
    }

    @Override
    public void deleteBoard(Long id) {
        BoardEntity boardEntity = boardRepository.findById(id)
                .orElseThrow(IllegalArgumentException::new);

        Optional<FileEntity> fileList = fileRepository.findByBoardEntity(boardEntity);
        if (fileList.isPresent()) {
            String fileNewName = fileList.get().getNewFileName();
            String filePath = "E:/full/upload/" + fileNewName;
            File deleteFile = new File(filePath);
            if (deleteFile.exists()) {
                deleteFile.delete();
                System.out.println("파일 삭제완료");
            } else {
            System.out.println("파일 존재하지 않음");
            }
            fileRepository.delete(fileList.get());
        }
        boardRepository.delete(boardEntity);
    }

    @Override
    public int replyCount(Long id) {
        return 0;
    }

    @Override
    public BoardDto boardDetail(Long boardId) {
        return null;
    }
}
