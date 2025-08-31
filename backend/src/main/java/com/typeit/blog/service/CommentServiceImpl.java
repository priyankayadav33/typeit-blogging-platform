package com.typeit.blog.service;

import com.typeit.blog.entity.BlogPost;
import com.typeit.blog.entity.Comment;
import com.typeit.blog.repository.BlogPostRepository;
import com.typeit.blog.repository.CommentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CommentServiceImpl implements CommentService {

    private final CommentRepository commentRepository;
    private final BlogPostRepository blogPostRepository;

    public CommentServiceImpl(CommentRepository commentRepository, BlogPostRepository blogPostRepository) {
        this.commentRepository = commentRepository;
        this.blogPostRepository = blogPostRepository;
    }

    @Override
    public Comment addComment(Long blogId, Comment comment) {
        BlogPost blog = blogPostRepository.findById(blogId)
                .orElseThrow(() -> new RuntimeException("Blog not found with id " + blogId));
        comment.setBlog(blog);
        return commentRepository.save(comment);
    }

    @Override
    public List<Comment> getCommentsByBlog(Long blogId) {
        BlogPost blog = blogPostRepository.findById(blogId)
                .orElseThrow(() -> new RuntimeException("Blog not found with id " + blogId));
        return commentRepository.findByBlog(blog);
    }

    @Override
    public Comment getCommentById(Long id) {
        return commentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Comment not found with id " + id));
    }

    @Override
    public Comment updateComment(Long id, Comment updatedComment) {
        return commentRepository.findById(id)
                .map(comment -> {
                    comment.setContent(updatedComment.getContent());
                    comment.setAuthor(updatedComment.getAuthor());
                    return commentRepository.save(comment);
                })
                .orElseThrow(() -> new RuntimeException("Comment not found with id " + id));
    }

    @Override
    public void deleteComment(Long id) {
        if (commentRepository.existsById(id)) {
            commentRepository.deleteById(id);
        } else {
            throw new RuntimeException("Comment not found with id " + id);
        }
    }
}
