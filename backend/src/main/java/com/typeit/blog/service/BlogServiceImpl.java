package com.typeit.blog.service;

import com.typeit.blog.entity.BlogPost;
import com.typeit.blog.repository.BlogPostRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BlogServiceImpl implements BlogService {

    private final BlogPostRepository blogPostRepository;

    public BlogServiceImpl(BlogPostRepository blogPostRepository) {
        this.blogPostRepository = blogPostRepository;
    }

    @Override
    public BlogPost createBlog(BlogPost blog) {
        return blogPostRepository.save(blog);
    }

    @Override
    public List<BlogPost> getAllBlogs() {
        return blogPostRepository.findAll();
    }

    @Override
    public BlogPost getBlogById(Long id) {
        return blogPostRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Blog not found with id " + id));
    }

    @Override
    public BlogPost updateBlog(Long id, BlogPost updatedBlog) {
        return blogPostRepository.findById(id)
                .map(blog -> {
                    blog.setTitle(updatedBlog.getTitle());
                    blog.setContent(updatedBlog.getContent());
                    blog.setAuthor(updatedBlog.getAuthor());
                    return blogPostRepository.save(blog);
                })
                .orElseThrow(() -> new RuntimeException("Blog not found with id " + id));
    }

    @Override
    public void deleteBlog(Long id) {
        if (blogPostRepository.existsById(id)) {
            blogPostRepository.deleteById(id);
        } else {
            throw new RuntimeException("Blog not found with id " + id);
        }
    }
}
