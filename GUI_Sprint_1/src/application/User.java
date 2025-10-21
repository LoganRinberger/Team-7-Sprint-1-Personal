package application;

public class User 
{
    private final String userId;
    private final String firstName;
    private final String lastName;
    private final String password;
    private final String role;
    private final boolean suspended;

    public User(String userId, String firstName, String lastName,
                String password, String role, boolean suspended) 
    {
        this.userId = userId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.password = password;
        this.role = role;
        this.suspended = suspended;
    }

    public String getUserId()     { return userId; }
    public String getFirstName()  { return firstName; }
    public String getLastName()   { return lastName; }
    public String getPassword()   { return password; }
    public String getRole()       { return role; }
    public boolean isSuspended()  { return suspended; }
}
