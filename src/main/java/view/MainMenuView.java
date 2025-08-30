package view;

import model.User;
import java.util.Scanner;

public class MainMenuView {
    private final ComputerView computerView = new ComputerView();
    private final UserView userView = new UserView();
    private final BillingView billingView = new BillingView();
    private final ReportView reportView = new ReportView();

    public void showMainMenu(User loggedInUser) {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("\n===== MAIN MENU =====");
            System.out.println("1. Manage Computers");
            System.out.println("2. Manage Users");
            System.out.println("3. Billing / Services");
            System.out.println("4. Revenue Reports");
            System.out.println("0. Exit");
            System.out.print("Choose an option: ");

            int choice = sc.nextInt();
            switch (choice) {
                case 1 -> computerView.showMenu();
                case 2 -> userView.showMenu();
                case 3 -> billingView.showMenu();
                case 4 -> reportView.showMenu();
                case 0 -> {
                    System.out.println("👋 Goodbye!");
                    return;
                }
                default -> System.out.println("❌ Invalid choice! Please try again.");
            }
        }
    }
}
