package lk.dp.healthcare.healthcare.security.auth;

public final class AuthResult {
    private final boolean success;
    private final String username;
    private final String role;
    private final String message;

    private AuthResult(boolean success, String username, String role, String message) {
        this.success = success; this.username = username; this.role = role; this.message = message;
    }

    public static AuthResult success(String username, String role) {
        return new AuthResult(true, username, role, "OK");
    }
    public static AuthResult fail(String message) {

        return new AuthResult(false, null, null, message);
    }

    public boolean isSuccess() {
        return success;
    }
    public String getUsername() {
        return username;
    }
    public String getRole() {
        return role;
    }
    public String getMessage() {
        return message;
    }
}

