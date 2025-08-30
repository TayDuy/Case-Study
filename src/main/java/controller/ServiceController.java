package controller;

import model.Service;
import repository.ServiceRepository;
import util.InputHelper;

import java.util.List;
import java.util.Optional;

public class ServiceController {
    private final ServiceRepository serviceRepository;

    public ServiceController(ServiceRepository serviceRepository) {
        this.serviceRepository = serviceRepository;
    }

    // Show all services
    public void showAll() {
        List<Service> services = serviceRepository.findAll();
        if (services.isEmpty()) {
            System.out.println("No services available.");
        } else {
            System.out.println("===== SERVICE LIST =====");
            for (Service s : services) {
                System.out.println(s);
            }
        }
    }

    // Add new service
    public void addService() {
        int id = InputHelper.inputInt("Enter service ID: ");
        String name = InputHelper.inputString("Enter service name: ");
        double price = InputHelper.inputDouble("Enter service price: ");

        Service service = new Service(id, name, price);
        serviceRepository.addNew(service);
        System.out.println("✅ New service added successfully!");
    }

    // Update service
    public void updateService() {
        int id = InputHelper.inputInt("Enter service ID to update: ");
        Optional<Service> service = serviceRepository.findById(id);

        if (service.isEmpty()) {
            System.out.println("❌ Service not found!");
            return;
        }

        String name = InputHelper.inputString("New name (press enter to skip): ");
        if (!name.isEmpty()) {
            service.get().setName(name);
        }

        String priceInput = InputHelper.inputString("New price (press enter to skip): ");
        if (!priceInput.isEmpty()) {
            service.get().setPrice(Double.parseDouble(priceInput));
        }

        serviceRepository.update(service.orElse(null));
        System.out.println("✅ Service updated successfully!");
    }

    // Delete service
    public void deleteService() {
        int id = InputHelper.inputInt("Enter service ID to delete: ");
        Optional<Service> service = serviceRepository.findById(id);

        if (service.isEmpty()) {
            System.out.println("❌ Service not found!");
            return;
        }

        serviceRepository.delete(id);
        System.out.println("✅ Service deleted successfully!");
    }
}

