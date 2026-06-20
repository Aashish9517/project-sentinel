package com.freelancer.firstproject.service;


import com.freelancer.firstproject.AccountStatus;
import com.freelancer.firstproject.dto.UserRequest;
import com.freelancer.firstproject.dto.UserResponse;
import com.freelancer.firstproject.entity.User;

import com.freelancer.firstproject.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;

import javax.sql.RowSet;
import java.util.List;

abstract public class UserServiceImpl implements UserService {


    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserServiceImpl(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public UserResponse createdUser(UserRequest request) {

        if(userRepository.existsByEmail(request.getEmail())){
            throw new RuntimeException("Email already exists");
        }

        User user = User.builder()
                .username(request.getUsername())
                .email(request.getEmail())
                .passwordHash(passwordEncoder.encode(request.getPassword()))
                .accountStatus(AccountStatus.ACTIVE)
                .build();

        User savedUser= userRepository.save(user);

        return mapToResponse(savedUser);
    }



    private UserResponse mapToResponse(User savedUser) {


        return UserResponse.builder()
                .userId(user.getUserId())
                .username(user.getUsername())
                .email(user.getEmail())
                .accountStatus(
                        user.getAccountStatus())
                .build();
    }
    }

