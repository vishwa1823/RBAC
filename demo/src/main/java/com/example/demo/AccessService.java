package com.example.demo;



import org.springframework.stereotype.Service;

@Service
public class AccessService {

    private final PermissionRepository permissionRepository;

    public AccessService(PermissionRepository permissionRepository) {
        this.permissionRepository = permissionRepository;
    }

    public boolean canAccess(String username, String permission) {
        return permissionRepository.userHasPermission(username, permission);
    }
}

