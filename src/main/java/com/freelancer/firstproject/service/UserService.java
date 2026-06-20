package com.freelancer.firstproject.service;

import com.freelancer.firstproject.dto.UserRequest;
import com.freelancer.firstproject.dto.UserResponse;

import java.util.List;

public interface UserService  {
    UserResponse createdUser(UserRequest request);
    UserResponse getUserById(long userId);
    List<UserResponse> getAllUsers();
    UserResponse updateUser(long userId, UserRequest request);
    void delete(long userId);
}
