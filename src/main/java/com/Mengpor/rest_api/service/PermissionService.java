package com.Mengpor.rest_api.service;

import java.util.List;

import org.springframework.data.domain.Page;

import com.Mengpor.rest_api.entity.PermissionEntity;

public interface PermissionService {
    
    public PermissionEntity insert(PermissionEntity permissionEntity);
    public PermissionEntity update(int id, PermissionEntity permissionEntity);
    public PermissionEntity getPermissionById(int id);
    public List<PermissionEntity> getAllPermissions();
    public Page<PermissionEntity> getPermissionPagination(int page, int size);

}
