package com.typeit.blog.service;

import com.typeit.blog.entity.User;

public interface AuthService {
    User register(User user);
    User login(String username, String password);
}
