package com.Mengpor.rest_api.service.impl;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.Mengpor.rest_api.entity.RoleEntity;
import com.Mengpor.rest_api.repository.RoleRepository;
import com.Mengpor.rest_api.service.RoleService;

@Service
public class RoleServiceImpl implements RoleService {

    private final RoleRepository roleRepository;

    public RoleServiceImpl(RoleRepository roleRepository){
        this.roleRepository = roleRepository;
    }

    @Override
    public RoleEntity insert(RoleEntity roleEntity) {
        if (roleEntity.getName() == null || roleEntity.getName().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Role name cannot be empty");
        }
        String roleName = roleEntity.getName().trim();
        if (roleName.length() < 3 || roleName.length() > 20) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Role name must be between 3 and 20 characters");
        }
        if (roleRepository.existsByName(roleName)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Role already exists");
        }
        roleEntity.setName(roleName);
        return roleRepository.save(roleEntity);
    }

    @Override
    public RoleEntity update(int id, RoleEntity roleEntity) {
        RoleEntity existingRole = roleRepository.findById(id).
        orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Role not found"));
        if (roleEntity.getName() == null || roleEntity.getName().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Role name cannot be empty");
        }
        String roleName = roleEntity.getName().trim();
        if (roleName.length() < 3 || roleName.length() > 20) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Role name must be between 3 and 20 characters");
        }
        if (roleRepository.existsByNameAndIdNot(roleName, id)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Role already exists");
        }
        existingRole.setName(roleName);
        existingRole.setDescription(roleEntity.getDescription());
        return roleRepository.save(existingRole);
    }

    @Override
    public RoleEntity getRoleById(int id) {
        return roleRepository.findById(id).
        orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Role not found"));
    }

    @Override
    public List<RoleEntity> getAllRole() {
        return roleRepository.findAll();
    }

    @Override
    public Page<RoleEntity> getRolePagination(int page, int size) {
        if (page < 0 || size < 1) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Page must be 0 or more and size must be 1 or more");
        }
        Pageable pageable = PageRequest.of(page, size ,Sort.by("id"));
        return roleRepository.findAll(pageable);
    }

}
