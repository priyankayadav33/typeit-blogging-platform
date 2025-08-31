package com.typeit.blog.service;

import com.typeit.blog.entity.BlogPost;
import java.util.List;

public interface BlogService {

    BlogPost createBlog(BlogPost blog);

    List<BlogPost> getAllBlogs();

    BlogPost getBlogById(Long id);

    BlogPost updateBlog(Long id, BlogPost blog);

    void deleteBlog(Long id);
}
