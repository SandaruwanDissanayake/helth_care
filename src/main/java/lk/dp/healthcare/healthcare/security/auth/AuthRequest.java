package lk.dp.healthcare.healthcare.security.auth;

public final class AuthRequest {
    private final String username;
    private final String password; // plaintext or hashed depending on decorator
    private final String role;     // new field for role

    public AuthRequest(String username, String password) {
        this(username, password, null); // default role = null
    }

    public AuthRequest(String username, String password, String role) {
        this.username = username;
        this.password = password;
        this.role = role;
    }

    public String getUsername() { return username; }
    public String getPassword() { return password; }
    public String getRole() { return role; }

    public AuthRequest withPassword(String newPassword) {
        return new AuthRequest(this.username, newPassword, this.role);
    }

    public AuthRequest withRole(String newRole) {
        return new AuthRequest(this.username, this.password, newRole);
    }
}
