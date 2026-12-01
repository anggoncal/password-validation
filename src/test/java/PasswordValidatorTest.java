import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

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

    @Test
    void containsDigit_shouldReturnTrueForOnlyDigits() {
        boolean expected = true;
        boolean actual = PasswordValidator.containsDigit("12345");
        assertEquals(expected, actual);
    }

    @Test
    void containsDigit_shouldIgnoreUnicodeDigit() {
        boolean expected = false;
        boolean actual = PasswordValidator.containsDigit("abc\u0663");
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
    void containsUpperAndLower_shouldReturnFalseWhenOnlyLowerCase() {
        boolean expected = false;
        boolean actual = PasswordValidator.containsUpperAndLower("qwerty12345");
        assertEquals(expected, actual);
    }

    @Test
    void containsUpperAndLower_shouldReturnFalseWhenOnlyUpperCase() {
        boolean expected = false;
        boolean actual = PasswordValidator.containsUpperAndLower("QWERTY12345");
        assertEquals(expected, actual);
    }

    @Test
    void containsUpperAndLower_shouldReturnFalseWhenOnly1Character() {
        boolean expected = false;
        boolean actual = PasswordValidator.containsUpperAndLower("Q");
        assertEquals(expected, actual);
    }

    //COMMON PASSWORD TESTS
    @Test
    void isCommonPassword_shouldReturnTrueForSamePassword() {
        boolean expected = true;
        boolean actual = PasswordValidator.isCommonPassword("password");
        assertEquals(expected, actual);
    }

    @Test
    void isCommonPassword_shouldReturnTrueForSamePasswordWithUppercase() {
        boolean expected = true;
        boolean actual = PasswordValidator.isCommonPassword("Password123");
        assertEquals(expected, actual);
    }

    @Test
    void isCommonPassword_shouldReturnFalseForDifferentPassword() {
        boolean expected = false;
        boolean actual = PasswordValidator.isCommonPassword("mynameis");
        assertEquals(expected, actual);
    }

    //SPECIAL CHARACTER TEST
    @Test
    void containsSpecialChar_shouldReturnTrueForOneSpecialChar() {
        boolean expected = true;
        boolean actual = PasswordValidator.containsSpecialChar("Qwerty12345!");
        assertEquals(expected, actual);
    }

    @Test
    void containsSpecialChar_shouldReturnFalseForZeroSpecialChar() {
        boolean expected = false;
        boolean actual = PasswordValidator.containsSpecialChar("Qwerty12345");
        assertEquals(expected, actual);
    }

    @Test
    void containsSpecialChar_shouldReturnTrueForMoreThanOneSpecialChar() {
        boolean expected = true;
        boolean actual = PasswordValidator.containsSpecialChar("@Qwerty12345!");
        assertEquals(expected, actual);
    }

    //VALID PASSWORD
    @Test
    void isValid_shouldReturnTrue_UpperLowerDigitSpecialCharMinLengthNotCommonPassword() {
        boolean expected = true;
        boolean actual = PasswordValidator.isValid("Qwerty12345!");
        assertEquals(expected, actual);
    }

    @Test
    void isValid_shouldReturnTrue_UpperLowerDigitMoreThan1SpecialCharMinLengthNotCommonPassword() {
        boolean expected = true;
        boolean actual = PasswordValidator.isValid("Qwerty12345@$$!");
        assertEquals(expected, actual);
    }

    @Test
    void isValid_shouldReturnTrue_MoreThan1UpperLowerDigitSpecialCharMinLengthNotCommonPassword() {
        boolean expected = true;
        boolean actual = PasswordValidator.isValid("QwerTy12345!");
        assertEquals(expected, actual);
    }

    @Test
    void isValid_shouldReturnFalse_NoUpperLowerDigitSpecialCharMinLengthNotCommonPassword() {
        boolean expected = false;
        boolean actual = PasswordValidator.isValid("qwerty12345!");
        assertEquals(expected, actual);
    }

    @Test
    void isValid_shouldReturnFalse_UpperLowerNoDigitSpecialCharMinLengthNotCommonPassword() {
        boolean expected = false;
        boolean actual = PasswordValidator.isValid("qwertyqwerty!");
        assertEquals(expected, actual);
    }

    @Test
    void isValid_shouldReturnFalse_UpperLowerDigitNoSpecialCharMinLengthNotCommonPassword() {
        boolean expected = false;
        boolean actual = PasswordValidator.isValid("Qwerty12345");
        assertEquals(expected, actual);
    }

    @Test
    void isValid_shouldReturnFalse_UpperLowerDigitSpecialCharNoMinLengthNotCommonPassword() {
        boolean expected = false;
        boolean actual = PasswordValidator.isValid("Qw12!");
        assertEquals(expected, actual);
    }

    @Test
    void isValid_shouldReturnFalse_UpperLowerDigitSpecialCharMinLengthYesCommonPassword() {
        boolean expected = false;
        boolean actual = PasswordValidator.isValid("PassWord123");
        assertEquals(expected, actual);
    }

    //GENERATE SECURE PASSWORD TESTS
    @Test
    void generateRandomPassword_shouldReturnTrue_ForValidPasswordOfLength8() {
        int expectedLength = 8;
        String password = PasswordValidator.generateRandomPassword(expectedLength);

        int actualLength = password.length();
        assertEquals(expectedLength, actualLength);

        boolean expectedValid = true;
        boolean actualValid = PasswordValidator.isValid(password);
        assertEquals(expectedValid, actualValid);
    }

    //PARAMETERIZED TESTS FOR MIN LENGTH
    @ParameterizedTest
    @ValueSource(strings = {"12345678", "123456789"})
    void hasMinLength_shouldReturnTrue(String password) {
        boolean expected = true;
        boolean actual = PasswordValidator.hasMinLength(password, 8);
        assertEquals(expected, actual);
    }

    @ParameterizedTest
    @ValueSource(strings = {"1234", "1234567"})
    void hasMinLength_shouldReturnFalse(String password) {
        boolean expected = false;
        boolean actual = PasswordValidator.hasMinLength(password, 8);
        assertEquals(expected, actual);
    }

    //PARAMETERIZED TESTS FOR CONTAINS DIGIT
    @ParameterizedTest
    @ValueSource(strings = {"12345678", "123456789"})
    void containsDigit_shouldReturnTrue(String password) {
        boolean expected = true;
        boolean actual = PasswordValidator.containsDigit(password);
        assertEquals(expected, actual);
    }

    @ParameterizedTest
    @ValueSource(strings = {"Qwertyasdf", "qwertycbhhj"})
    void containsDigit_shouldReturnFalse(String password) {
        boolean expected = false;
        boolean actual = PasswordValidator.containsDigit(password);
        assertEquals(expected, actual);
    }

    //PARAMETERIZED TESTS FOR UPPER AND LOWER CASE
    @ParameterizedTest
    @ValueSource(strings = {"Qwertyasdf", "qwerTycBhhj"})
    void containsUpperAndLower_shouldReturnTrue(String password) {
        boolean expected = true;
        boolean actual = PasswordValidator.containsUpperAndLower(password);
        assertEquals(expected, actual);
    }

    @ParameterizedTest
    @ValueSource(strings = {"qwertyasdf", "qwertycbhhj"})
    void containsUpperAndLower_shouldReturnFalse(String password) {
        boolean expected = false;
        boolean actual = PasswordValidator.containsUpperAndLower(password);
        assertEquals(expected, actual);
    }

    //PARAMETERIZED TESTS FOR IS COMMON PASSWORD
    @ParameterizedTest
    @ValueSource(strings = {"Password123", "ABCdef123"})
    void isCommonPassword_shouldReturnTrue(String password) {
        boolean expected = true;
        boolean actual = PasswordValidator.isCommonPassword(password);
        assertEquals(expected, actual);
    }

    @ParameterizedTest
    @ValueSource(strings = {"holaholahola", "adiosadiosadios"})
    void isCommonPassword_shouldReturnFalse(String password) {
        boolean expected = false;
        boolean actual = PasswordValidator.isCommonPassword(password);
        assertEquals(expected, actual);
    }

    //PARAMETERIZED TESTS FOR CONTAINS SPECIAL CHARACTER
    @ParameterizedTest
    @ValueSource(strings = {"Password123!!", "%ABCdef123*"})
    void containsSpecialChar_shouldReturnTrue(String password) {
        boolean expected = true;
        boolean actual = PasswordValidator.containsSpecialChar(password);
        assertEquals(expected, actual);
    }

    @ParameterizedTest
    @ValueSource(strings = {"Password123", "^ABCdef123#"})
    void containsSpecialChar_shouldReturnFalse(String password) {
        boolean expected = false;
        boolean actual = PasswordValidator.containsSpecialChar(password);
        assertEquals(expected, actual);
    }

    //PARAMETERIZED TESTS FOR IS VALID
    @ParameterizedTest
    @ValueSource(strings = {"HolaTengo23$", "@011226@Hello"})
    void isValid_shouldReturnTrue(String password) {
        boolean expected = true;
        boolean actual = PasswordValidator.isValid(password);
        assertEquals(expected, actual);
    }

    @ParameterizedTest
    @ValueSource(strings = {"buenosDias23", "hallo123%!@"})
    void isValid_shouldReturnFalse(String password) {
        boolean expected = false;
        boolean actual = PasswordValidator.isValid(password);
        assertEquals(expected, actual);
    }
}