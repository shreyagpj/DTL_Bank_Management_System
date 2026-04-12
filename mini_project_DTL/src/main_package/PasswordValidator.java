package main_package;

public class PasswordValidator {

    public static boolean isValid(String password) {
        
        // check length
        if (password.length() < 8) {
            return false;
        }

        boolean hasUpper = false;
        boolean hasLower = false;
        boolean hasDigit = false;

        // check each character
        for (char ch : password.toCharArray()) {
            if (Character.isUpperCase(ch)) {
                hasUpper = true;
            } 
            else if (Character.isLowerCase(ch)) {
                hasLower = true;
            } 
            else if (Character.isDigit(ch)) {
                hasDigit = true;
            }
        }

        // return true only if all conditions met
        return hasUpper && hasLower && hasDigit;
    }
}
