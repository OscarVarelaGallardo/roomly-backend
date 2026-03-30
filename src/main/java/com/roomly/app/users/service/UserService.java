package com.roomly.app.users.service;

import com.roomly.app.users.dto.UpdateUserRequest;
import com.roomly.app.users.dto.UserResponse;

public interface UserService {

    UserResponse getById(Long id);

    UserResponse getByEmail(String email);

    UserResponse updateUser(Long id, UpdateUserRequest request);

    void deleteUser(Long id);
}
