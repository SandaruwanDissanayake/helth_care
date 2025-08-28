package lk.dp.healthcare.healthcare.controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;
import lk.dp.healthcare.healthcare.database.DatabaseConnection;
import lk.dp.healthcare.healthcare.model.AuthUser;
import lk.dp.healthcare.healthcare.security.Role;
import lk.dp.healthcare.healthcare.security.SessionContext;
import lk.dp.healthcare.healthcare.security.auth.AuthRequest;
import lk.dp.healthcare.healthcare.security.auth.AuthResult;
import lk.dp.healthcare.healthcare.security.chain.AuthHandler;
import lk.dp.healthcare.healthcare.security.chain.RoleCheckHandler;
import lk.dp.healthcare.healthcare.security.chain.UsernamePasswordHandler;
import lk.dp.healthcare.healthcare.security.service.AuthenticationService;
import lk.dp.healthcare.healthcare.security.service.BasicAuthenticationService;
import lk.dp.healthcare.healthcare.security.service.EncryptionDecorator;
import lk.dp.healthcare.healthcare.security.service.LoggingDecorator;

import java.io.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.prefs.Preferences;

public class LoginController {

    @FXML private TextField txtUsername;
    @FXML private PasswordField txtPassword;
    @FXML private CheckBox chkRemember;
    @FXML private Button btnLogin;
    @FXML private Label lblError;

    private static final String CREDENTIALS_FILE = "user_credentials.ser";
    private static final String PREFS_NODE = "lk.dp.healthcare.healthcare";
    private static final String REMEMBER_ME_KEY = "rememberMe";
    private static final String USERNAME_KEY = "username";

    @FXML
    public void initialize() {
        // Load saved credentials if "Remember me" was checked previously
        loadSavedCredentials();
    }

    @FXML
    private void handleLogin() {
        String username = txtUsername.getText().trim();
        String password = txtPassword.getText().trim();

        if (username.isEmpty() || password.isEmpty()) {
            showError("Please enter both username and password");
            return;
        }

        AuthHandler usernamePasswordHandler=new UsernamePasswordHandler();
        AuthHandler roleHandler=new RoleCheckHandler();
        usernamePasswordHandler.setNext(roleHandler);

        AuthenticationService base = new BasicAuthenticationService(usernamePasswordHandler);
        AuthenticationService authenticationService=new LoggingDecorator(new EncryptionDecorator(base));

        AuthRequest request=new AuthRequest(username, password);
        AuthResult result=authenticationService.authenticate(request);

        if (result.isSuccess()){
            System.out.println("Successfully logged in"+result.getUsername()+" "+Role.valueOf(result.getRole()));
            navigateToDashboard(result.getUsername(),result.getRole());
        }else{
            System.out.println("Failed to log in");
        }

//        String sql = "SELECT * FROM users WHERE email = ? AND password = ?";
//
//        try (Connection conn = DatabaseConnection.getConnection();
//             PreparedStatement stmt = conn.prepareStatement(sql)) {
//
//            stmt.setString(1, username);
//            stmt.setString(2, password);
//
//            ResultSet rs = stmt.executeQuery();
//
//            if (rs.next()) {
//                // Login successful
//                System.out.println("Login successful! Welcome " + rs.getString("email"));
//
//                String dbRole=rs.getString("role");
//                String dbEmail=rs.getString("email");
//                // TODO: redirect to dashboard scene
//                navigateToDashboard(dbEmail,dbRole);
//
//            } else {
//                // Login failed
//                System.out.println("Invalid username or password.");
//            }
//
//        } catch (SQLException e) {
//            e.printStackTrace();
//        }

    }
    private void navigateToDashboard(String username,String role) {
        try {
            Stage currentStage = (Stage) btnLogin.getScene().getWindow();

            SessionContext.init(username, Role.valueOf(role.toUpperCase()));

            FXMLLoader loader = new FXMLLoader(getClass().getResource("/lk/dp/healthcare/healthcare/view/dashboard.fxml"));
            Parent root = loader.load();

            // Get the dashboard controller and pass user data
            DashboardController dashboardController = loader.getController();
            dashboardController.initializeUserData(username,role);

            Scene scene = new Scene(root);
            currentStage.setScene(scene);
            currentStage.setTitle("Healthcare Dashboard - Welcome " + username);
            currentStage.centerOnScreen();

        } catch (IOException e) {
            showError("Failed to load dashboard: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private void loadSavedCredentials() {
        Preferences prefs = Preferences.userRoot().node(PREFS_NODE);
        boolean rememberMe = prefs.getBoolean(REMEMBER_ME_KEY, false);

        if (rememberMe) {
            String username = prefs.get(USERNAME_KEY, "");
            txtUsername.setText(username);
            chkRemember.setSelected(true);

            // For security, we don't auto-fill password, but we could load from secure storage
            // txtPassword.setText(loadPasswordFromSecureStorage());
        }
    }

    private boolean saveCredentials(String username, String password) {
        try {
            // Save to Java Preferences (for simple storage)
            Preferences prefs = Preferences.userRoot().node(PREFS_NODE);
            prefs.putBoolean(REMEMBER_ME_KEY, true);
            prefs.put(USERNAME_KEY, username);

            // For more secure storage, you could encrypt the password
            // prefs.put(PASSWORD_KEY, encryptPassword(password));

            // Alternatively, save to serialized file (less secure)
            AuthUser authUser = new AuthUser(generateUserId(), username, password);
            authUser.setRememberMe(true);

            try (ObjectOutputStream oos = new ObjectOutputStream(
                    new FileOutputStream(CREDENTIALS_FILE))) {
                oos.writeObject(authUser);
            }

            return true;

        } catch (Exception e) {
            System.err.println("Failed to save credentials: " + e.getMessage());
            return false;
        }
    }

    private void clearSavedCredentials() {
        try {
            // Clear preferences
            Preferences prefs = Preferences.userRoot().node(PREFS_NODE);
            prefs.remove(REMEMBER_ME_KEY);
            prefs.remove(USERNAME_KEY);

            // Delete credentials file
            File file = new File(CREDENTIALS_FILE);
            if (file.exists()) {
                file.delete();
            }

        } catch (Exception e) {
            System.err.println("Failed to clear credentials: " + e.getMessage());
        }
    }

    private String generateUserId() {
        return "user_" + System.currentTimeMillis();
    }

    private void showError(String message) {
        lblError.setText(message);
        lblError.setVisible(true);
    }

    @FXML
    private void handleForgotPassword() {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Forgot Password");
        alert.setHeaderText("Contact Administrator");
        alert.setContentText("Please contact your system administrator to reset your password.");
        alert.showAndWait();
    }
}