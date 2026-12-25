package com.Mengpor.rest_api.service;

import java.util.List;

import org.springframework.data.domain.Page;

import com.Mengpor.rest_api.entity.RoleEntity;

public interface RoleService {

    public RoleEntity insert(RoleEntity roleEntity);
    public RoleEntity update(int id, RoleEntity roleEntity);
    public RoleEntity getRoleById(int id);
    public List<RoleEntity> getAllRole();
    public Page<RoleEntity> getRolePagination(int page, int size);
    
}
