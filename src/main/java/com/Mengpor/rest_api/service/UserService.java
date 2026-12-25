package com.Mengpor.rest_api.service;

import java.util.List;

import org.springframework.data.domain.Page;

import com.Mengpor.rest_api.entity.UserEntity;

public interface UserService {

    public UserEntity insert(UserEntity userEntity);
    public UserEntity update(int id, UserEntity userEntity);
    public UserEntity getUserById(int id);
    public List<UserEntity> getAllUser();
    public Page<UserEntity> getUserPagination(int page, int size);
}
