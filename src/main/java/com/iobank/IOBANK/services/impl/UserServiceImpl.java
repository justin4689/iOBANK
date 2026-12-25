package com.iobank.IOBANK.services.impl;

import com.iobank.IOBANK.dtos.UserRequest;
import com.iobank.IOBANK.dtos.UserResponse;
import com.iobank.IOBANK.entities.UserEntity;
import com.iobank.IOBANK.repositories.UserRepository;
import com.iobank.IOBANK.services.UserService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public UserResponse createUser(UserRequest request) {
        UserEntity user = new UserEntity();
        user.setFirstName(request.getFirstName());
        user.setLastName(request.getLastName());
        user.setUserName(request.getUserName());
        user.setDob(request.getDob());
        user.setTel(request.getTel());
        user.setGender(request.getGender());
        user.setPassword(request.getPassword()); // TODO: hasher le mot de passe (BCrypt)
        UserEntity saved = userRepository.save(user);
        return toResponse(saved);
    }

    @Override
    public UserResponse getUserByid(String id) {
        UserEntity user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
        return toResponse(user);
    }

    @Override
    public List<UserResponse> getAllUsers() {
        return userRepository.findAll().stream().map(this::toResponse).toList();
    }

    @Override
    public void deleteUser(String id) {
        if (!userRepository.existsById(id)) {
            throw new RuntimeException("User not found");
        }
        userRepository.deleteById(id);
    }

    private UserResponse toResponse(UserEntity user) {
        UserResponse response = new UserResponse();
        response.setId(user.getId());
        response.setFirstName(user.getFirstName());
        response.setLastName(user.getLastName());
        response.setUserName(user.getUserName());
        response.setTel(user.getTel());
        response.setGender(user.getGender());
        response.setTag(user.getTag());
        response.setCreateAt(user.getCreateAt());
        return response;
    }
}
