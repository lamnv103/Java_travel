package Login;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class EmailValidator {
    // Regular expression pattern for email validation
    private static final String EMAIL_PATTERN = 
        "^[_A-Za-z0-9-\\+]+(\\.[_A-Za-z0-9-]+)*@"
        + "[A-Za-z0-9-]+(\\.[A-Za-z0-9]+)*(\\.[A-Za-z]{2,})$";
    
    private static final Pattern pattern = Pattern.compile(EMAIL_PATTERN);
    
    /**
     * Validate an email address
     * @param email The email to validate
     * @return true if the email is valid, false otherwise
     */
    public static boolean validate(String email) {
        if (email == null) {
            return false;
        }
        Matcher matcher = pattern.matcher(email);
        return matcher.matches();
    }
}
