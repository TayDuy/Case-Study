package view;

import controller.ReportController;
import model.Invoice;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ReportView {
    private final ReportController reportController = new ReportController();
    // Demo: temporary invoice list (later should be loaded from repository)
    private final List<Invoice> invoices = new ArrayList<>();

    public void showMenu() {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("\n===== REVENUE REPORTS =====");
            System.out.println("1. Daily Report");
            System.out.println("2. Monthly Report");
            System.out.println("0. Back");
            System.out.print("Choose an option: ");

            int choice = sc.nextInt();
            switch (choice) {
                case 1 -> reportController.generateDailyReport(invoices, LocalDate.now());
                case 2 -> reportController.generateMonthlyReport(invoices);
                case 0 -> { return; }
                default -> System.out.println("❌ Invalid choice!");
            }
        }
    }
}
