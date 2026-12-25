package com.Mengpor.rest_api.controller;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.Mengpor.rest_api.entity.PermissionEntity;
import com.Mengpor.rest_api.service.PermissionService;

import io.swagger.v3.oas.annotations.parameters.RequestBody;

@RestController
@RequestMapping("/permission")
public class PerrmissionController {

    private final PermissionService permissionService;

    public PerrmissionController(PermissionService permissionService) {
        this.permissionService = permissionService;
    }

    @PostMapping()
    public PermissionEntity insert(@RequestBody PermissionEntity permissionEntity) {
        return permissionService.insert(permissionEntity);
    }

    @PutMapping("/{id}")
    public PermissionEntity update(@PathVariable int id, @RequestBody PermissionEntity permissionEntity) {
        return permissionService.update(id, permissionEntity);
    }

    @GetMapping("/{id}")
    public PermissionEntity getPermissionById(@PathVariable int id) {
        return permissionService.getPermissionById(id);
    }

    @GetMapping("/all")
    public List<PermissionEntity> getAllPermissions() {
        return permissionService.getAllPermissions();
    }

    @GetMapping("/pagination")
    public Page<PermissionEntity> getPermissionPagination(
        @RequestParam(defaultValue = "0") int page, 
        @RequestParam(defaultValue = "10") int size) {
        return permissionService.getPermissionPagination(page, size);
    }
}
