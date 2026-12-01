import java.util.Locale;

public class PasswordValidator {
    static void main(String[] args) {
        System.out.println("Hello World");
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
}
