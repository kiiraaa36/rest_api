package com.Mengpor.rest_api.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.Mengpor.rest_api.entity.PermissionEntity;
import com.Mengpor.rest_api.entity.RolePermissionEntity;
import com.Mengpor.rest_api.service.RolePermissionService;

@RestController
@RequestMapping("/role-permission")
public class RolePermissionController {

    private final RolePermissionService rolePermissionService;

    public RolePermissionController (RolePermissionService rolePermissionService){
        this.rolePermissionService = rolePermissionService;
    }

    @GetMapping("/{roleId}")
    public List<PermissionEntity> getAllPermissionsByRoleId(@PathVariable int roleId){
        return rolePermissionService.getPermissionByRoleId(roleId);
    }

    @PostMapping()
    public RolePermissionEntity assignPermissionToRole(@RequestParam int roleId, @RequestParam int permissionId){
        return rolePermissionService.assingPermissionToRole(roleId, permissionId);
    }
}
