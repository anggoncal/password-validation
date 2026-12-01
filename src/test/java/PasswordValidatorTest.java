import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PasswordValidatorTest {

    @Test
    void hasMinLength_shouldReturnTrueForMoreThan8Characters() {
        boolean expected = true;
        boolean actual = PasswordValidator.hasMinLength("Qwerty12345", 8);
        assertEquals(expected, actual);
    }

    @Test
    void hasMinLength_shouldReturnFalseForLessThan8Characters() {
        boolean expected = false;
        boolean actual = PasswordValidator.hasMinLength("Qwerty", 8);
        assertEquals(expected, actual);
    }

    @Test
    void hasMinLength_shouldReturnFalseForEmptyString() {
        boolean expected = false;
        boolean actual = PasswordValidator.hasMinLength("", 8);
        assertEquals(expected, actual);
    }

    @Test
    void hasMinLength_shouldReturnFalseForNull() {
        boolean expected = false;
        boolean actual = PasswordValidator.hasMinLength(null, 8);
        assertEquals(expected, actual);
    }

    @Test
    void containsDigit() {
    }

    @Test
    void containsUpperAndLower() {
    }

    @Test
    void isCommonPassword() {
    }

    @Test
    void containsSpecialChar() {
    }

    @Test
    void isValid() {
    }
}