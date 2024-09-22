package com.fitPass.demo.model.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import com.fitPass.demo.model.entity.Comment;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
public class CommentDTO {

    private Long id;
    private String text;
    private LocalDateTime createdAt;
    private UserDTO user;
    private CommentDTO comment;

    public CommentDTO(Comment comment){
        this.id = comment.getId();;
        this.text = comment.getText();
        this.createdAt = comment.getCreatedAt();
        this.user = new UserDTO(comment.getBelongsTo());
        if(comment.getRepliesTo() != null){
            this.comment =  new CommentDTO(comment.getRepliesTo());
        }

    }

}
