package com.Mengpor.rest_api.service.impl;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.Mengpor.rest_api.entity.RoleEntity;
import com.Mengpor.rest_api.entity.RoleUserEntity;
import com.Mengpor.rest_api.entity.UserEntity;
import com.Mengpor.rest_api.repository.RoleRepository;
import com.Mengpor.rest_api.repository.RoleUserRepository;
import com.Mengpor.rest_api.repository.UserRepository;
import com.Mengpor.rest_api.service.RoleUserService;

@Service
public class RoleUserServiceImpl implements RoleUserService {

    private final RoleUserRepository roleUserRepository;
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;

    public RoleUserServiceImpl (RoleUserRepository roleUserRepository,
                                UserRepository userRepository, RoleRepository roleRepository){
        this.roleUserRepository = roleUserRepository;
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
    }

    @Override
    public RoleUserEntity assignRoleToUser(int userId, int roleId) {
        UserEntity user = userRepository.findById(userId)
        .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));
        RoleEntity role = roleRepository.findById(roleId)
        .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Role not found"));

        if (roleUserRepository.existsByUserIdAndRoleId(userId, roleId)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "User already has this role");
        }

        RoleUserEntity roleUserEntity = new RoleUserEntity();
        roleUserEntity.setUser(user);
        roleUserEntity.setRole(role);
        return roleUserRepository.save(roleUserEntity);
    }

    @Override
    public List<RoleEntity> getAllRolesByUserId(int userId) {
        if (!userRepository.existsById(userId)){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found");
        }
        return roleUserRepository.getAllRolesByUserId(userId);
    }

}
