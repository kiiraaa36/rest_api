package com.Mengpor.rest_api.service.impl;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.Mengpor.rest_api.entity.PermissionEntity;
import com.Mengpor.rest_api.entity.RoleEntity;
import com.Mengpor.rest_api.entity.RolePermissionEntity;
import com.Mengpor.rest_api.repository.PermissionRepository;
import com.Mengpor.rest_api.repository.RolePermissionRepository;
import com.Mengpor.rest_api.repository.RoleRepository;
import com.Mengpor.rest_api.service.RolePermissionService;

@Service
public class RolePermissionServiceImpl implements RolePermissionService {

    private final RolePermissionRepository rolePermissionRepository;
    private final PermissionRepository permissionRepository;
    private final RoleRepository roleRepository;

    public RolePermissionServiceImpl (RolePermissionRepository rolePermissionRepository,
        PermissionRepository permissionRepository, RoleRepository roleRepository){
        this.rolePermissionRepository = rolePermissionRepository;
        this.permissionRepository = permissionRepository;
        this.roleRepository = roleRepository;
    }

    @Override
    public List<PermissionEntity> getPermissionByRoleId(int roleId) {
        if (!roleRepository.existsById(roleId)){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Role not found");
        }
        return rolePermissionRepository.getAllPermissionsByRoleId(roleId);
    }

    @Override
    public RolePermissionEntity assingPermissionToRole(int roleId, int permissionId) {
        RoleEntity role = roleRepository.findById(roleId)
        .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Role not found"));
        PermissionEntity permission = permissionRepository.findById(permissionId)
        .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Permission not found"));

        if (rolePermissionRepository.existsByRoleIdAndPermissionId(roleId, permissionId)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Role already has this permission");
        }

        RolePermissionEntity rolePermissionEntity = new RolePermissionEntity();
        rolePermissionEntity.setRole(role);
        rolePermissionEntity.setPermission(permission);
        return rolePermissionRepository.save(rolePermissionEntity);
    }

}
