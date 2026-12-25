package com.Mengpor.rest_api.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "role_permission")
public class RolePermissionEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "role_id")
    private RoleEntity role;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "permission_id")
    private PermissionEntity permission;

    public RoleEntity getRole() {
        return role;
    }
    public RoleEntity setRole(RoleEntity role) {
        this.role = role;
        return role;
    }

    public PermissionEntity getPermission() {
        return permission;
    }
    public PermissionEntity setPermission(PermissionEntity permission) {
        this.permission = permission;
        return permission;
    }

}
