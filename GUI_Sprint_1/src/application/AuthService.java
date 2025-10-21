package application;

import java.util.HashMap;
import java.util.Map;

public class AuthService {
    private final Map<String, User> users = new HashMap<>();

    //One premade user per role
    public static AuthService demo() 
    {
        AuthService svc = new AuthService();
        svc.users.put("la001", new User("la001","Logan","Rinberger","LRLA001a!",  Roles.LA, false)); // League Admin
        svc.users.put("lo101", new User("lo101","Sam","Harnage","SHTO001o!", Roles.LO, false)); // League Official
        svc.users.put("to555", new User("to555","Seth","Tucker","STTO001o!",   Roles.TO, false)); // Team Official
        return svc;
    }

    public AuthResult authenticate(String userId, String password, String role) 
    {
        if (userId == null || userId.isBlank())     return AuthResult.fail("User ID is required");
        if (password == null || password.isBlank()) return AuthResult.fail("Password is required");
        if (role == null || role.isBlank())         return AuthResult.fail("Please choose your role (LA/LO/TO)");
        if (!PasswordPolicy.isValid(password))      return AuthResult.fail("Password does not meet policy");

        User u = users.get(userId);
        if (u == null)                         return AuthResult.fail("Unknown User ID");
        if (u.isSuspended())                   return AuthResult.fail("Account is suspended. Contact a League Admin.");
        if (!u.getRole().equals(role))         return AuthResult.fail("Role mismatch for this account");
        if (!u.getPassword().equals(password)) return AuthResult.fail("Incorrect password");

        return AuthResult.ok(u);
    }

    public static class AuthResult 
    {
        public final boolean success;
        public final String error;
        public final User user;

        private AuthResult(boolean success, String error, User user) 
        {
            this.success = success; this.error = error; this.user = user;
        }
        public static AuthResult ok(User u)       { return new AuthResult(true, null, u); }
        public static AuthResult fail(String err) { return new AuthResult(false, err, null); }
    }
}
