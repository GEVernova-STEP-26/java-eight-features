@FunctionalInterface
public interface UserValidator {
    boolean validate(String value) throws UserRegistrationException;
}