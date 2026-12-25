package com.Mengpor.rest_api.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.Mengpor.rest_api.entity.RoleEntity;
import com.Mengpor.rest_api.entity.RoleUserEntity;

@Repository
public interface RoleUserRepository extends JpaRepository<RoleUserEntity, Integer> {

    @Query("SELECT ru.role FROM RoleUserEntity ru WHERE ru.user.id = :userId")
    List<RoleEntity> getAllRolesByUserId(@Param("userId") int userId);

    public boolean existsByUserIdAndRoleId(int userId, int roleId);
    
}
