package util;

public class Validator {

    // Username: 3-20 ký tự, chỉ cho phép chữ cái, số, dấu gạch dưới
    public static boolean isValidUsername(String username) {
        return username != null && username.matches("^[a-zA-Z0-9_]{3,20}$");
    }

    // Password: >=6 ký tự, có ít nhất 1 chữ cái và 1 số
    public static boolean isValidPassword(String password) {
        return password != null && password.matches("^(?=.*[A-Za-z])(?=.*\\d)[A-Za-z\\d!@#$%^&*]{6,}$");
    }

    // Email: định dạng cơ bản (abc@domain.com)
    public static boolean isValidEmail(String email) {
        return email != null && email.matches("^[\\w._%+-]+@[\\w.-]+\\.[A-Za-z]{2,6}$");
    }
}
