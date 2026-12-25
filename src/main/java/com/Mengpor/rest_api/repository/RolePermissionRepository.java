package com.Mengpor.rest_api.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.Mengpor.rest_api.entity.PermissionEntity;
import com.Mengpor.rest_api.entity.RolePermissionEntity;

@Repository
public interface RolePermissionRepository extends JpaRepository<RolePermissionEntity, Integer> {

    @Query("SELECT p.permission FROM RolePermissionEntity p WHERE p.role.id = :roleId")
    public List<PermissionEntity> getAllPermissionsByRoleId(@Param("roleId") int roleId);

    public boolean existsByRoleIdAndPermissionId(int roleId, int permissionId);


}
