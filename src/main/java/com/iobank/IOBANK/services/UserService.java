package com.iobank.IOBANK.services;

import com.iobank.IOBANK.dtos.UserRequest;
import com.iobank.IOBANK.dtos.UserResponse;

import java.util.List;

public interface UserService


{

    UserResponse  createUser(UserRequest request) ;

    UserResponse getUserByid (String id ) ;

    List<UserResponse>getAllUsers();

    void deleteUser (String id) ;


}
