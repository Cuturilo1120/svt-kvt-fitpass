package com.fitPass.demo.service;

import com.fitPass.demo.model.dto.CommentDTO;
import com.fitPass.demo.model.entity.Comment;

public interface CommentService {
    Comment create(CommentDTO commentDTO);
}
