package model;

import java.time.LocalDateTime;

public class RevenueReport {
    private LocalDateTime date;
    private double totalRevenue;

    public RevenueReport() {
        this.date = LocalDateTime.now();
        this.totalRevenue = 0.0;
    }

    public RevenueReport(LocalDateTime date, double totalRevenue) {
        this.date = date;
        this.totalRevenue = totalRevenue;
    }

    public LocalDateTime getDate() {
        return date;
    }

    public void setDate(LocalDateTime date) {
        this.date = date;
    }

    public double getTotalRevenue() {
        return totalRevenue;
    }

    public void setTotalRevenue(double totalRevenue) {
        if (totalRevenue < 0) {
            throw new IllegalArgumentException("Total revenue cannot be negative");
        }
        this.totalRevenue = totalRevenue;
    }


    public void addRevenue(double amount) {
        if (amount < 0) {
            throw new IllegalArgumentException("Revenue to add cannot be negative");
        }
        this.totalRevenue += amount;
    }

    @Override
    public String toString() {
        return "RevenueReport{" +
                "date=" + date +
                ", totalRevenue=" + totalRevenue +
                '}';
    }
}
