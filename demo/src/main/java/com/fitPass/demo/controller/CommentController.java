package com.fitPass.demo.controller;

import com.fitPass.demo.model.dto.CommentDTO;
import com.fitPass.demo.model.entity.Comment;
import com.fitPass.demo.service.CommentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/comments")
public class CommentController {

    @Autowired
    private CommentService commentService;

    @PostMapping
    public ResponseEntity<CommentDTO> create(@RequestBody @Validated CommentDTO commentDTO) {
        Comment comment = commentService.create(commentDTO);
        if (comment == null) {
            return new ResponseEntity<>(null, HttpStatus.BAD_REQUEST);
        }
        CommentDTO createdCommentDTO = new CommentDTO(comment);
        return new ResponseEntity<>(createdCommentDTO, HttpStatus.OK);
    }
}
