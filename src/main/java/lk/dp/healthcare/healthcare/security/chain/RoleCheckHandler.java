package lk.dp.healthcare.healthcare.security.chain;

import lk.dp.healthcare.healthcare.database.DatabaseConnection;
import lk.dp.healthcare.healthcare.security.auth.AuthRequest;
import lk.dp.healthcare.healthcare.security.auth.AuthResult;
import lk.dp.healthcare.healthcare.security.Role;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class RoleCheckHandler extends AbstractAuthHandler {
    @Override
    public AuthResult handle(AuthRequest req) {
        // Call next first
        AuthResult result = callNext(req);
        if (!result.isSuccess()) return result;

        String roleStr = result.getRole();

        if (roleStr == null) {
            // Fetch from DB
            try (Connection conn = DatabaseConnection.getConnection()) {
                PreparedStatement ps = conn.prepareStatement(
                        "SELECT role FROM users WHERE email = ?"
                );
                ps.setString(1, req.getUsername());
                var rs = ps.executeQuery();

                if (rs.next()) {
                    roleStr = rs.getString("role");
                    result = AuthResult.success(req.getUsername(), roleStr);
                } else {
                    return AuthResult.fail("Role not found for user");
                }
            } catch (SQLException e) {
                return AuthResult.fail("DB error while checking role: " + e.getMessage());
            }
        }

        try {
            Role.valueOf(roleStr.toUpperCase());
            return result; // valid role
        } catch (IllegalArgumentException ex) {
            return AuthResult.fail("Invalid role: " + roleStr);
        }
    }

}

