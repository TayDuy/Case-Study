package controller;

import model.Computer;
import model.Invoice;
import model.Service;
import repository.ServiceRepository;
import service.BillingService;
import util.InputHelper;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class BillingController {
    private final BillingService billingService = new BillingService();
    private final ServiceRepository serviceRepository = new ServiceRepository();

    public void createInvoice(Computer computer) {
        System.out.println("💻 Start billing for computer: " + computer.getName());

        LocalDateTime start = LocalDateTime.now();
        System.out.println("👉 Enter services (0 to stop):");

        List<Service> selectedServices = new ArrayList<>();
        while (true) {
            int serviceId = InputHelper.inputInt("Enter service ID: ");
            if (serviceId == 0) break;

            Optional<Service> s = serviceRepository.findById(serviceId);
            if (s.isPresent()) {
                selectedServices.add(s.get());
                System.out.println("✅ Added service: " + s.get());
            } else {
                System.out.println("❌ Service not found!");
            }
        }

        // Simulate usage time
        LocalDateTime end = start.plusHours(InputHelper.inputInt("Enter usage hours: "));

        Invoice invoice = billingService.createInvoice(computer, selectedServices, start, end);
        System.out.println("===== INVOICE =====");
        System.out.println(invoice);
    }
}
