package com.Mengpor.rest_api.service;

import java.util.List;

import com.Mengpor.rest_api.entity.PermissionEntity;
import com.Mengpor.rest_api.entity.RolePermissionEntity;

public interface RolePermissionService {

    public List<PermissionEntity> getPermissionByRoleId(int roleId);

    public RolePermissionEntity assingPermissionToRole(int roleId, int permissionId);

}
