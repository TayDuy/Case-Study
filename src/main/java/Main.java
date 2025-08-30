import model.User;
import view.LoginView;
import view.MainMenuView;

public class Main {
    public static void main(String[] args) {
        LoginView loginView = new LoginView();
        MainMenuView mainMenuView = new MainMenuView();

        // User must log in before accessing the main menu
        User loggedInUser = null;
        while (loggedInUser == null) {
            loggedInUser = loginView.showLoginForm();
            if (loggedInUser == null) {
                System.out.println("❌ Invalid username or password, please try again!");
            }
        }

        System.out.println("✅ Login successful. Welcome, " + loggedInUser.getUsername() + "!");
        mainMenuView.showMainMenu(loggedInUser);
    }
}
