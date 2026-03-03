package com.deploy.praktikum1.service;

import com.deploy.praktikum1.model.dto.UserAddRequest;
import com.deploy.praktikum1.model.dto.UserDto;
import java.util.List;

public interface UserService {
    UserDto addUser(UserAddRequest request);      // camelCase
    List<UserDto> getAllUser();
    UserDto getUserById(String id);
    UserDto updateUser(String id, UserAddRequest request); // camelCase
    void deleteUser(String id);                    // camelCase
}