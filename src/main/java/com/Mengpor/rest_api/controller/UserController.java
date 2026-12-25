package com.Mengpor.rest_api.controller;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.Mengpor.rest_api.entity.UserEntity;
import com.Mengpor.rest_api.service.UserService;



@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService){
        this.userService = userService;
    }

    @PostMapping()
    public UserEntity insert(@RequestBody UserEntity userEntity){
        return userService.insert(userEntity);
    }

    @PutMapping("/{id}")
    public UserEntity update(@PathVariable int id, @RequestBody UserEntity userEntity){
        return userService.update(id,userEntity);
    }

    @GetMapping("/{id}")
    public UserEntity getUserById(@PathVariable int id){
        return userService.getUserById(id);
    }

    @GetMapping("/all")
    public List<UserEntity> getAllUser(){
        return userService.getAllUser();
    }

    @GetMapping("/pagination")
    public Page<UserEntity> getUserPagination(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size){
        return userService.getUserPagination(page, size);
    }
}
