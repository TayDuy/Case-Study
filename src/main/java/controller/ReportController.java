package controller;

import model.Invoice;
import model.RevenueReport;
import service.RevenueService;

import java.time.LocalDate;
import java.util.List;

public class ReportController {
    private final RevenueService revenueService = new RevenueService();

    // Daily revenue report
    public void generateDailyReport(List<Invoice> invoices, LocalDate date) {
        RevenueReport report = revenueService.generateDailyReport(invoices, date);
        System.out.println("📊 Daily revenue report for " + date + ": " + report.getTotalRevenue());
    }

    // Monthly revenue report
    public void generateMonthlyReport(List<Invoice> invoices, int month, int year) {
        double total = revenueService.calculateRevenueByDate(invoices, month, year);
        System.out.println("📊 Monthly revenue report for " + month + "/" + year + ": " + total);
    }
}
