package com.Mengpor.rest_api.service;

import java.util.List;

import com.Mengpor.rest_api.entity.RoleEntity;
import com.Mengpor.rest_api.entity.RoleUserEntity;

public interface RoleUserService {

    public List<RoleEntity> getAllRolesByUserId(int userId);

    public RoleUserEntity assignRoleToUser(int userId, int roleId);
}
