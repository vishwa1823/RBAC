package com.example.demo;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class PermissionRepositoryImple implements PermissionRepository {

    private final JdbcTemplate jdbcTemplate;

    public PermissionRepositoryImple(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public boolean userHasPermission(String username, String permissionName) {

        String sql =
                "SELECT COUNT(*) FROM users u " +
                        "JOIN user_roles ur ON u.id = ur.user_id " +
                        "JOIN role_permissions rp ON ur.role_id = rp.role_id " +
                        "JOIN permissions p ON rp.permission_id = p.id " +
                        "WHERE u.username = ? AND p.permission_name = ?";

        try {
            Integer count = jdbcTemplate.queryForObject(
                    sql,
                    Integer.class,
                    username,
                    permissionName
            );
            return count != null && count > 0;
        } catch (Exception e) {
            return false;
        }
    }

}
