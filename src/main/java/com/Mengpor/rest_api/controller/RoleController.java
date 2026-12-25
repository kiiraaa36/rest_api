package com.Mengpor.rest_api.controller;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.Mengpor.rest_api.entity.RoleEntity;
import com.Mengpor.rest_api.service.RoleService;



@RestController
@RequestMapping("/roles")
public class RoleController {

    private final RoleService roleService;

    public RoleController(RoleService roleService){
        this.roleService = roleService;
    }

    @PostMapping()
    public RoleEntity insert(@RequestBody RoleEntity entity){
        return roleService.insert(entity);
    }

    @PutMapping("/{id}")
    public RoleEntity update(@PathVariable int id, @RequestBody RoleEntity entity){
        return roleService.update(id, entity);
    }

    @GetMapping("/{id}")
    public RoleEntity getById(@PathVariable int id){
        return roleService.getRoleById(id);
    }

    @GetMapping("/all")
    public List<RoleEntity> getRole(){
        return roleService.getAllRole();
    }

    @GetMapping("/pagination")
    public Page<RoleEntity> getRolePagination(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size) {
        return roleService.getRolePagination(page, size);
    }    

}
