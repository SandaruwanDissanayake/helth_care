package lk.dp.healthcare.healthcare.model;



import java.io.*;
import java.util.prefs.Preferences;

public class AuthUser implements Serializable {
    private String userId;
    private String username;
    private String password;
    private boolean rememberMe;

    public AuthUser(String userId, String username, String password) {
        this.userId = userId;
        this.username = username;
        this.password = password;
    }


    public String getUserId() {
        return userId;
    }
    public String getUsername() {
        return username;
    }
    public String getPassword() {
        return password;
    }
    public boolean isRememberMe() {
        return rememberMe;
    }
    public void setRememberMe(boolean rememberMe) {
        this.rememberMe = rememberMe;
    }
}
