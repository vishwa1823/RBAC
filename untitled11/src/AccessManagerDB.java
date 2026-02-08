import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class AccessManagerDB {

    public static boolean canAccess(String username, String permissionName) {

        String query =
                "SELECT p.permission_name " +
                        "FROM users u " +
                        "JOIN user_roles ur ON u.id = ur.user_id " +
                        "JOIN role_permissions rp ON ur.role_id = rp.role_id " +
                        "JOIN permissions p ON rp.permission_id = p.id " +
                        "WHERE u.username = ? AND p.permission_name = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setString(1, username);
            ps.setString(2, permissionName);

            ResultSet rs = ps.executeQuery();

            return rs.next(); // if any row exists → ALLOWED

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
}