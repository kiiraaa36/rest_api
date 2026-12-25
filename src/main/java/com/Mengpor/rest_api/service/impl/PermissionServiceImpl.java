package com.Mengpor.rest_api.service.impl;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.Mengpor.rest_api.entity.PermissionEntity;
import com.Mengpor.rest_api.repository.PermissionRepository;
import com.Mengpor.rest_api.service.PermissionService;

@Service
public class PermissionServiceImpl implements PermissionService {

    private final PermissionRepository permissionRepository;

    public PermissionServiceImpl(PermissionRepository permissionRepository) {
        this.permissionRepository = permissionRepository;
    }

    @Override
    public PermissionEntity insert(PermissionEntity permissionEntity) {
        if (permissionEntity.getName() == null || permissionEntity.getName().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Permission name cannot be empty");
        }
        String permissionName = permissionEntity.getName().trim();
        if (permissionName.length() < 3 || permissionName.length() > 20) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Permission name must be between 3 and 20 characters");
        }
        if (permissionRepository.existsByName(permissionName)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Permission name already exists");
        }
        permissionEntity.setName(permissionName);
        return permissionRepository.save(permissionEntity);
    }

    @Override
    public PermissionEntity update(int id, PermissionEntity permissionEntity) {
        PermissionEntity existingPermission = permissionRepository.findById(id).
        orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Permission not found"));
        if (permissionEntity.getName() == null || permissionEntity.getName().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Permission name cannot be empty");
        }
        String permissionName = permissionEntity.getName().trim();
        if (permissionName.length() < 3 || permissionName.length() > 20) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Permission name must be between 3 and 20 characters");
        }
        if (permissionRepository.existsByNameAndIdNot(permissionName, id)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Permission name already exists");
        }
        existingPermission.setName(permissionName);
        existingPermission.setDescription(permissionEntity.getDescription());
        return permissionRepository.save(existingPermission);
    }
    
    @Override
    public PermissionEntity getPermissionById(int id) {
        return permissionRepository.findById(id).
        orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Permission not found"));
    }

    @Override
    public List<PermissionEntity> getAllPermissions() {
        return permissionRepository.findAll();
    }

    @Override
    public Page<PermissionEntity> getPermissionPagination(int page, int size) {
        if (page < 0 || size < 1) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Page must be 0 or more and size must be 1 or more");
        }
        Pageable pageable = PageRequest.of(page, size, Sort.by("id"));
        return permissionRepository.findAll(pageable);
    }

}
