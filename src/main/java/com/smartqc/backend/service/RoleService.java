package com.smartqc.backend.service;

import com.smartqc.backend.entity.Role;
import com.smartqc.backend.repository.RoleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class RoleService {

    @Autowired
    private RoleRepository roleRepository;

    // Create Role
    public Role createRole(Role role) {
        return roleRepository.save(role);
    }

    // Get all roles
    public List<Role> getAllRoles() {
        return roleRepository.findAll();
    }

    // Delete role by ID
    public void deleteRole(Long id) {
        roleRepository.deleteById(id);
    }
}
