import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class UserRegistrationTest {
    @Test
    public void givenValidFirstName_ShouldReturnTrue() throws UserRegistrationException {
        Assertions.assertTrue(
                UserRegistration.firstNameValidator.validate("Hrudaya")
        );
    }
    @Test
    public void givenInvalidFirstName_ShouldThrowException() {
        Assertions.assertThrows(UserRegistrationException.class, () -> {
            UserRegistration.firstNameValidator.validate("hr");
        });
    }

    @Test
    public void givenValidLastName_ShouldReturnTrue() throws UserRegistrationException {
        Assertions.assertTrue(
                UserRegistration.lastNameValidator.validate("Guttikonda")
        );
    }

    @Test
    public void givenValidEmail_ShouldReturnTrue() throws UserRegistrationException {
        Assertions.assertTrue(
                UserRegistration.emailValidator.validate("hrudayaguttikonda@gmail.com")
        );
    }

    @Test
    public void givenValidMobile_ShouldReturnTrue() throws UserRegistrationException {
        Assertions.assertTrue(
                UserRegistration.mobileValidator.validate("91 7207888590")
        );
    }

    @Test
    public void givenValidPassword_ShouldReturnTrue() throws UserRegistrationException {
        Assertions.assertTrue(
                UserRegistration.passwordValidator.validate("G1zDe$e7h5")
        );
    }
}
