package kh.edu.istad.Ecommerce.service;

import kh.edu.istad.Ecommerce.dto.UserCreateRequest;
import kh.edu.istad.Ecommerce.dto.UserResponse;

import java.util.List;
import java.util.UUID;

public interface UserService {

    //delete user by ID
    //return type
    //parameter type

    List<UserResponse> getAll();

    UserResponse getById(UUID id);

    void deleteById(UUID id);

    UserResponse create(UserCreateRequest userCreateRequest);
}
