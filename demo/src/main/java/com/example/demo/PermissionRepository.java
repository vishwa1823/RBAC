package com.example.demo;



public interface PermissionRepository {
    boolean userHasPermission(String username, String permissionName);
}
