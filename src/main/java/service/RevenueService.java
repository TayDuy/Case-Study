package service;

import model.Invoice;
import model.RevenueReport;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class RevenueService {

    // Tính tổng doanh thu theo ngày
    public double calculateRevenueByDate(List<Invoice> invoices, LocalDate date) {
        double total = 0;
        if (invoices != null) {
            for (Invoice invoice : invoices) {
                if (invoice.getEndTime() != null &&
                        invoice.getEndTime().toLocalDate().equals(date)) {
                    total += invoice.getTotalAmount();
                }
            }
        }
        return total;
    }

    // Tính tổng doanh thu theo tháng
    public double calculateRevenueByMonth(List<Invoice> invoices, int year, int month) {
        double total = 0;
        if (invoices != null) {
            for (Invoice invoice : invoices) {
                if (invoice.getEndTime() != null &&
                        invoice.getEndTime().getYear() == year &&
                        invoice.getEndTime().getMonthValue() == month) {
                    total += invoice.getTotalAmount();
                }
            }
        }
        return total;
    }

    // Lấy báo cáo doanh thu từng ngày (RevenueReport)
    public List<RevenueReport> generateDailyReport(List<Invoice> invoices) {
        List<RevenueReport> reportList = new ArrayList<>();

        if (invoices != null) {
            for (Invoice invoice : invoices) {
                if (invoice.getEndTime() != null) {
                    // lấy ngày (không lấy giờ phút giây)
                    LocalDate date = invoice.getEndTime().toLocalDate();

                    // kiểm tra trong list đã có ngày này chưa
                    RevenueReport existing = null;
                    for (RevenueReport report : reportList) {
                        if (report.getDate().toLocalDate().equals(date)) {
                            existing = report;
                            break;
                        }
                    }

                    // nếu đã có thì cộng thêm
                    if (existing != null) {
                        existing.setTotalRevenue(existing.getTotalRevenue() + invoice.getTotalAmount());
                    } else {
                        // nếu chưa có thì thêm mới
                        reportList.add(new RevenueReport(invoice.getEndTime(), invoice.getTotalAmount()));
                    }
                }
            }
        }

        return reportList;
    }
}

