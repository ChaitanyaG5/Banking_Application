package com.spring.banking.service;

import com.spring.banking.dto.AuthRequest;
import com.spring.banking.dto.AuthResponse;
import com.spring.banking.dto.RegisterRequest;
import com.spring.banking.entity.User;
import java.util.List;

public interface UserService {
    AuthResponse register(RegisterRequest request);
    AuthResponse login(AuthRequest request);
    List<User> getAllUsers();
    void deleteUser(Long id);
}
