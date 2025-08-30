package service;

import model.Computer;
import model.Invoice;
import model.Service;
import model.User;

import java.time.LocalDateTime;
import java.util.List;

public class BillingService {

    // Calculate computer usage fee
    public double calculateComputerUsage(Computer computer, LocalDateTime startTime, LocalDateTime endTime) {
        if (computer == null) {
            return 0;
        }
        return computer.calculateUsageFee(startTime, endTime);
    }

    // Calculate total service fee
    public double calculateServiceFee(List<Service> services) {
        double total = 0;
        if (services != null) {
            for (Service service : services) {
                total += service.getPrice();
            }
        }
        return total;
    }

    // Calculate total fee (computer + services)
    public double calculateTotalFee(Computer computer, List<Service> services,
                                    LocalDateTime startTime, LocalDateTime endTime) {
        double usageFee = calculateComputerUsage(computer, startTime, endTime);
        double serviceFee = calculateServiceFee(services);
        return usageFee + serviceFee;
    }

    // Create new invoice
    public Invoice createInvoice(User user,
                                 Computer computer,
                                 List<Service> services,
                                 LocalDateTime startTime, LocalDateTime endTime) {
        double totalAmount = calculateTotalFee(computer, services, startTime, endTime);
        return new Invoice(computer.getId(), computer, user, services, startTime, endTime, totalAmount);
    }
}
