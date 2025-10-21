package application;

import java.util.regex.Pattern;

public final class PasswordPolicy 
{
    private PasswordPolicy() {}

    //≥6 chars, at least 1 upper, 1 lower, 1 digit, 1 special in !@#$%^&*
    private static final Pattern RULE = Pattern.compile
    (
        "^(?=.*[A-Z])(?=.*[a-z])(?=.*\\d)(?=.*[!@#$%^&*]).{6,}$"
    );

    public static boolean isValid(String pwd) 
    {
        return pwd != null && RULE.matcher(pwd).matches();
    }

    public static String description() 
    {
        return "Password must be ≥6 chars and include upper, lower, digit, and one of !@#$%^&*.";
    }
}
