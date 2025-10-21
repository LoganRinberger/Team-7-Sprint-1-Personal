package application;

import javafx.scene.control.Alert;

public class LoginController 
{
    private final AuthService auth;
    private final SessionManager session;

    public LoginController(AuthService auth, SessionManager session) 
    {
        this.auth = auth; this.session = session;
    }

    public boolean tryLogin(String firstName, String lastName,
                            String userId, String password, String role) 
    {

        AuthService.AuthResult res = auth.authenticate(userId, password, role);
        if (!res.success) 
        {
            alert("Login failed", res.error, Alert.AlertType.ERROR);
            return false;
        }

        User u = res.user;
        boolean mismatch = false;
        if (firstName != null && !firstName.isBlank())
            mismatch |= !u.getFirstName().equalsIgnoreCase(firstName);
        if (lastName != null && !lastName.isBlank())
            mismatch |= !u.getLastName().equalsIgnoreCase(lastName);

        session.login(u);

        String msg = String.format("Welcome, %s %s (\"%s\" as %s)",
                u.getFirstName(), u.getLastName(), u.getUserId(), u.getRole());
        if (mismatch) msg += "\n(Note: entered name doesn't match records; continuing for demo.)";

        alert("Success", msg, Alert.AlertType.INFORMATION);
        return true;
    }

    public void logout() 
    {
        session.logout();
    }

    private static void alert(String header, String content, Alert.AlertType type) 
    {
        Alert a = new Alert(type);
        a.setTitle("LMS");
        a.setHeaderText(header);
        a.setContentText(content);
        a.showAndWait();
    }
}
