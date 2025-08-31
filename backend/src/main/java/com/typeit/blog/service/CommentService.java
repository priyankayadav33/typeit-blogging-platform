package com.typeit.blog.service;

import com.typeit.blog.entity.Comment;
import java.util.List;

public interface CommentService {

    Comment addComment(Long blogId, Comment comment);

    List<Comment> getCommentsByBlog(Long blogId);

    Comment getCommentById(Long id);

    Comment updateComment(Long id, Comment comment);

    void deleteComment(Long id);
}
