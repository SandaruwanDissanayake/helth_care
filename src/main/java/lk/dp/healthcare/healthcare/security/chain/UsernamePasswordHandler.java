package lk.dp.healthcare.healthcare.security.chain;

import lk.dp.healthcare.healthcare.database.DatabaseConnection;
import lk.dp.healthcare.healthcare.security.auth.AuthRequest;
import lk.dp.healthcare.healthcare.security.auth.AuthResult;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class UsernamePasswordHandler extends AbstractAuthHandler {
    @Override
    public AuthResult handle(AuthRequest req) {
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(
                     "SELECT password, role FROM users WHERE email = ?")) {

            ps.setString(1, req.getUsername());
            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) return AuthResult.fail("User not found");

                String storedHash = rs.getString("password");
                String role = rs.getString("role");

                // req.getPassword() should already be hashed if EncryptionDecorator applied
                if (!storedHash.equals(req.getPassword())) {
                    return AuthResult.fail("Invalid credentials");
                }

                // ✅ Attach role immediately to AuthResult
                AuthResult result = AuthResult.success(req.getUsername(), role);

                // ✅ Pass enriched result to next handler
                if (next != null) {
                    return next.handle(req.withRole(role)); // optional: extend AuthRequest to carry role
                }

                return result;
            }
        } catch (Exception e) {
            return AuthResult.fail("DB error: " + e.getMessage());
        }
    }
}

