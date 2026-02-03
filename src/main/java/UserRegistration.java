import java.util.regex.Pattern;

public class UserRegistration {

    //first name
    public static UserValidator firstNameValidator = input -> {
        String pattern = "^[A-Z][a-z]{2,}$";
        if (Pattern.matches(pattern, input))
            return true;
        throw new UserRegistrationException(
                UserRegistrationException.ExceptionType.INVALID_FIRST_NAME,
                "Invalid First Name"
        );
    };

    //last name
    public static UserValidator lastNameValidator = input -> {
        String pattern = "^[A-Z][a-z]{2,}$";
        if (Pattern.matches(pattern, input))
            return true;
        throw new UserRegistrationException(
                UserRegistrationException.ExceptionType.INVALID_LAST_NAME,
                "Invalid Last Name"
        );
    };

    //email
    public static UserValidator emailValidator = input -> {
        String pattern =
                "^[a-zA-Z0-9]+([._+-][a-zA-Z0-9]+)*@[a-zA-Z0-9]+\\.[a-zA-Z]{2,}(\\.[a-zA-Z]{2,})?$";
        if (Pattern.matches(pattern, input))
            return true;
        throw new UserRegistrationException(
                UserRegistrationException.ExceptionType.INVALID_EMAIL,
                "Invalid Email"
        );
    };

    //mobile no
    public static UserValidator mobileValidator = input -> {
        String pattern = "^[0-9]{2}\\s[0-9]{10}$";
        if (Pattern.matches(pattern, input))
            return true;
        throw new UserRegistrationException(
                UserRegistrationException.ExceptionType.INVALID_MOBILE,
                "Invalid Mobile Number"
        );
    };

    //password
    public static UserValidator passwordValidator = input -> {
        String pattern =
                "^(?=.*[A-Z])(?=.*[0-9])(?=[^@#$%^&+=]*[@#$%^&+=][^@#$%^&+=]*$).{8,}$";
        if (Pattern.matches(pattern, input))
            return true;
        throw new UserRegistrationException(
                UserRegistrationException.ExceptionType.INVALID_PASSWORD,
                "Invalid Password"
        );
    };
}