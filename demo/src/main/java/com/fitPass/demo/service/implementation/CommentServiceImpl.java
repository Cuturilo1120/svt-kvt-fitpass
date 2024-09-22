package com.fitPass.demo.service.implementation;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.fitPass.demo.model.dto.CommentDTO;
import com.fitPass.demo.model.entity.Comment;
import com.fitPass.demo.model.entity.User;
import com.fitPass.demo.repository.CommentRepository;
import com.fitPass.demo.service.CommentService;

import java.time.LocalDateTime;

@Service
public class CommentServiceImpl implements CommentService {

    @Autowired
    CommentRepository commentRepository;

    @Override
    public Comment create(CommentDTO commentDTO) {
        Comment comment = new Comment();
        comment.setText(commentDTO.getText());
        User user = new User(commentDTO.getUser());
        comment.setBelongsTo(user);
        comment.setCreatedAt(LocalDateTime.now());
        if(commentDTO.getComment() != null){
            comment.setRepliesTo(new Comment(commentDTO.getComment()));
        }
        return commentRepository.save(comment);
    }

}
