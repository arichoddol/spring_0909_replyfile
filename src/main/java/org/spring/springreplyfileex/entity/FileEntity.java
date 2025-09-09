package org.spring.springreplyfileex.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@AllArgsConstructor
@NoArgsConstructor
@ToString
@Getter
@Setter
@Builder
@Entity
@Table(name = "jpa_file_tb1")
public class FileEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "file_id")
    public Long id;

    @Column(nullable = false)
    private String oldFileName;  // 원래 이름

    @Column(nullable = false)
    private String NewFileName;  // DB 저장 이름

    @CreationTimestamp
    @Column(updatable = false)
    private LocalDateTime createTime;

    @UpdateTimestamp
    @Column(insertable = false)
    private LocalDateTime updateTime;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "board_id")
    private BoardEntity boardEntity;

    public static FileEntity toFileEntity(BoardEntity boardEntity, String oldFileName, String newFileName) {
        FileEntity fet = new FileEntity();

        fet.setBoardEntity(boardEntity);
        fet.setOldFileName(oldFileName);
        fet.setNewFileName(newFileName);

        return fet;
    }
}
