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
            if (Character.isDigit(i)) {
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
        return true;
    }

    public static boolean containsSpecialChar(String password, String allowed){
        return true;
    }

    public static boolean isValid(String password) {
        return true;
    }
}
