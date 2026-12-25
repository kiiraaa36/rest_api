package com.Mengpor.rest_api.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.Mengpor.rest_api.entity.PermissionEntity;

@Repository
public interface PermissionRepository extends JpaRepository<PermissionEntity, Integer> {

    boolean existsByName(String name);
    
    boolean existsByNameAndIdNot(String name, Integer id);

}
