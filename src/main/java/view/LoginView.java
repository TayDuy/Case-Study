package view;

import controller.LoginController;
import model.User;
import util.InputHelper;

public class LoginView {
    private final LoginController loginController = new LoginController();

    // Return User if login success, otherwise null
    public User showLoginForm() {
        String username = InputHelper.inputString("Enter username: ");
        String password = InputHelper.inputString("Enter password: ");

        User user = loginController.login(username, password);
        if (user != null) {
            System.out.println("✅ Login successful! Welcome " + user.getUsername());
            return user;
        } else {
            System.out.println("❌ Invalid username or password!");
            return null;
        }
    }
}
