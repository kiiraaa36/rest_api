package com.Mengpor.rest_api.service.impl;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.Mengpor.rest_api.entity.UserEntity;
import com.Mengpor.rest_api.repository.UserRepository;
import com.Mengpor.rest_api.service.UserService;

@Service
public class UserServiceImpl implements UserService{

    private final UserRepository userRepository;

    public UserServiceImpl (UserRepository userRepository){
        this.userRepository = userRepository;
    }

    @Override
    public UserEntity insert(UserEntity userEntity) {
        // empty nickName validation
        if (userEntity.getNickName() == null || userEntity.getNickName().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Nickname cannot be empty");
        }
        // nickName length validation
        String nickName = userEntity.getNickName().trim();
        if (nickName.length() < 3 || nickName.length() > 20) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Nickname must be between 3 and 20 characters");
        }
        
        // empty username validation
        if (userEntity.getUsername() == null || userEntity.getUsername().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Username cannot be empty");
        }
        // username length validation
        String username = userEntity.getUsername().trim();
        if (username.length() < 3 || username.length() > 20) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Username must be between 3 and 20 characters");
        }
        // existing username validation
        if (userRepository.existsByUsername(username)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Username already exists");
        }
        userEntity.setNickName(nickName);
        userEntity.setUsername(username);
        return userRepository.save(userEntity);
    }

    @Override
    public UserEntity update(int id, UserEntity userEntity) {

        UserEntity existingUser = userRepository.findById(id)
        .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));
        // empty nickName validation
        if (userEntity.getNickName() == null || userEntity.getNickName().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Nickname cannot be empty");
        }
        // nickName length validation
        String nickName = userEntity.getNickName().trim();
        if (nickName.length() < 3 || nickName.length() > 20) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Nickname must be between 3 and 20 characters");
        }
        // empty username validation
        if (userEntity.getUsername() == null || userEntity.getUsername().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Username cannot be empty");
        }
        // username length validation
        String username = userEntity.getUsername().trim();
        if (username.length() < 3 || username.length() > 20) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Username must be between 3 and 20 characters");
        }
        // existing username validation
        if (userRepository.existsByUsernameAndIdNot(username, id)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Username already exists");
        }
        existingUser.setNickName(nickName);
        existingUser.setUsername(username);
        existingUser.setPassword(userEntity.getPassword());
        existingUser.setAccountNonExpired(userEntity.getAccountNonExpired());
        existingUser.setAccountNonLocked(userEntity.getAccountNonLocked());
        existingUser.setCredentialsNonExpired(userEntity.getCredentialsNonExpired());
        existingUser.setEnabled(userEntity.getEnabled());
        
        return userRepository.save(existingUser);
        
    }

    @Override
    public UserEntity getUserById(int id) {
        return userRepository.findById(id).
        orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));
    }

    @Override
    public List<UserEntity> getAllUser() {
        return userRepository.findAll();
    }

    @Override
    public Page<UserEntity> getUserPagination(int page, int size) {
        if (page < 0 || size < 1) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Page must be 0 or more and size must be 1 or more");
        }
        Pageable pageable = PageRequest.of(page, size, Sort.by("id"));
        return userRepository.findAll(pageable);
    }
}