package application;

public class SessionManager 
{
    private User currentUser;

    public void login(User u)   { this.currentUser = u; }
    public void logout()        { this.currentUser = null; }
    public boolean isLoggedIn() { return currentUser != null; }
    public User getCurrentUser(){ return currentUser; }
}
