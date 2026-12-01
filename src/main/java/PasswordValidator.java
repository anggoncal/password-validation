import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class PasswordValidator {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int failedAttempts = 0;

        while (true) {
            System.out.print("Enter a password: ");
            String password = scanner.nextLine();

            List<String> errors = PasswordValidator.getValidationErrors(password);

            if (errors.isEmpty()) {
                System.out.println("Valid password.");
                break;
            }

            System.out.println("Invalid password. Please try again.");
            for (String error : errors) {
                System.out.println(error);
            }

            failedAttempts++;
            if (failedAttempts == 2) {
                String suggestion = PasswordValidator.generateRandomPassword(8);
                System.out.println("Suggested password: " + suggestion);
            }
        }
        scanner.close();
    }

    public static boolean hasMinLength(String password, int minLength){
        if (password == null) {
            return false;
        }

        int length = password.length();
        return length >= minLength;
    }

    public static boolean containsDigit(String password){
        char[] chars = password.toCharArray();
        for (char i : chars) {
            if (i >= '0' && i <= '9') {
                return true;
            }
        }
        return false;
    }

    public static boolean containsUpperAndLower(String password){
        char[] chars = password.toCharArray();
        int upperCaseCount = 0;
        int lowerCaseCount = 0;

        for (char i : chars) {
            if (Character.isUpperCase(i)) {
                upperCaseCount++;
            } else if (Character.isLowerCase(i)) {
                lowerCaseCount++;
            }
        }

        return upperCaseCount > 0 && lowerCaseCount > 0;
    }

    public static boolean isCommonPassword(String password){
        String[] commonPasswords = {"abcdef123", "12345678", "password", "password123", "qwerty123"};
        String normalized = password == null ? "" : password.trim().toLowerCase(Locale.ROOT);

        for (String commonPassword : commonPasswords) {
            if (commonPassword.equals(normalized)) {
                return true;
            }
        }
        return false;
    }

    public static boolean containsSpecialChar(String password){
        char[] specialChar = {'!', '@', '$', '%', '&', '*', '?'};
        char[] chars = password.toCharArray();

        for(char c : chars){
            for(char c2 : specialChar){
                if(c == c2){
                    return true;
                }
            }
        }

        return false;
    }

    public static boolean isValid(String password) {
        return PasswordValidator.hasMinLength(password, 8)
                && PasswordValidator.containsDigit(password)
                && PasswordValidator.containsUpperAndLower(password)
                && PasswordValidator.containsSpecialChar(password)
                && !PasswordValidator.isCommonPassword(password);
    }

    public static String generateRandomPassword(int length) {
        if (length < 8) {
            throw new IllegalArgumentException("Password length must be at least 8.");
        }

        SecureRandom random = new SecureRandom();
        String allChars = "0123456789"
                + "ABCDEFGHIJKLMNOPQRSTUVWXYZ"
                + "abcdefghijklmnopqrstuvwxyz"
                + "!@$%&*?";

        for (;;) {
            String password = "";

            for (int i = 0; i < length; i++) {
                int index = random.nextInt(allChars.length());
                password += allChars.charAt(index);
            }

            if (isValid(password)) {
                return password;
            }
        }
    }

    public static List<String> getValidationErrors(String password) {
        List<String> errors = new ArrayList<>();

        if(!hasMinLength(password, 8)){
            errors.add("Password must have at least 8 characters.");
        }
        if(!containsDigit(password)){
            errors.add("Password must contain at least 1 digit.");
        }
        if(!containsUpperAndLower(password)){
            errors.add("Password must contain at least 1 uppercase and 1 lowercase.");
        }
        if(isCommonPassword(password)){
            errors.add("Password is a common and insecure password.");
        }
        if(!containsSpecialChar(password)){
            errors.add("Password must contain at least 1 special character from the following: !, @, $, %, &, *, ?.");
        }

        return errors;
    }
}
