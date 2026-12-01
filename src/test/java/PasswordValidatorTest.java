import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PasswordValidatorTest {

    //MINIMUM LENGTH TESTS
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

    //CONTAINS DIGIT (0-9) TESTS
    @Test
    void containsDigit_shouldReturnFalseForNoDigits() {
        boolean expected = false;
        boolean actual = PasswordValidator.containsDigit("Qwerty");
        assertEquals(expected, actual);
    }

    @Test
    void containsDigit_shouldReturnTrueFor1Digit() {
        boolean expected = true;
        boolean actual = PasswordValidator.containsDigit("Qwerty1");
        assertEquals(expected, actual);
    }

    @Test
    void containsDigit_shouldReturnTrueForMoreThan1Digit() {
        boolean expected = true;
        boolean actual = PasswordValidator.containsDigit("Qwerty12345");
        assertEquals(expected, actual);
    }

    //UPPER- AND LOWERCASE TEST
    @Test
    void containsUpperAndLower_shouldReturnTrue() {
        boolean expected = true;
        boolean actual = PasswordValidator.containsUpperAndLower("Qwerty12345");
        assertEquals(expected, actual);
    }

    @Test
    void containsUpperAndLower_shouldReturnFalse() {
        boolean expected = false;
        boolean actual = PasswordValidator.containsUpperAndLower("qwerty12345");
        assertEquals(expected, actual);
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