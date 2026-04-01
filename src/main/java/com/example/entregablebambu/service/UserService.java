package com.example.entregablebambu.service;

import com.example.entregablebambu.entity.User;

public interface UserService {
    User register(User user);
    User findByUsername(String username);

}
