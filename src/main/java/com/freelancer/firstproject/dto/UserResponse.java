package com.freelancer.firstproject.dto;

import com.freelancer.firstproject.AccountStatus;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class UserResponse {


    private long userId;
    private String username;
    private String email;
    private AccountStatus accountStatus;

}
