package com.Mengpor.rest_api.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.Mengpor.rest_api.entity.RoleEntity;
import com.Mengpor.rest_api.entity.RoleUserEntity;
import com.Mengpor.rest_api.service.RoleUserService;

@RestController
@RequestMapping("/role-user")
public class RoleUserController {

     private final RoleUserService roleUserService;

    public RoleUserController(RoleUserService roleUserService) {
        this.roleUserService = roleUserService;
    }

    @GetMapping("/{userId}")
    public List<RoleEntity> getAllRolesByUserId(@PathVariable int userId) {
        return roleUserService.getAllRolesByUserId(userId);
    }

    @PostMapping()
    public RoleUserEntity assignRoleToUser(@RequestParam int userId, @RequestParam int roleId){
        return roleUserService.assignRoleToUser(userId, roleId);
    }

}
