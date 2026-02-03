import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.junit.jupiter.api.Assertions;

public class EmailParameterizedTest {

    @ParameterizedTest
    @ValueSource(strings = {
            "abc@yahoo.com",
            "abc-100@yahoo.com",
            "abc.100@yahoo.com",
            "abc111@abc.com",
            "abc.xyz@abc.co.in"
    })
    public void givenValidEmails_ShouldReturnTrue(String email) throws UserRegistrationException {
        Assertions.assertTrue(
                UserRegistration.emailValidator.validate(email)
        );
    }
}
