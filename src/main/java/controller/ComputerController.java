package controller;

import model.Computer;
import repository.ComputerRepository;
import util.InputHelper;

import java.util.List;
import java.util.Optional;

public class ComputerController {
    private final ComputerRepository computerRepository;

    public ComputerController(ComputerRepository computerRepository) {
        this.computerRepository = computerRepository;
    }

    // Show all computers
    public void showAll() {
        List<Computer> computers = computerRepository.findAll();
        if (computers.isEmpty()) {
            System.out.println("No computers found.");
        } else {
            System.out.println("===== COMPUTER LIST =====");
            for (Computer c : computers) {
                System.out.println(c);
            }
        }
    }

    // Add new computer
    public void addComputer() {
        int id = InputHelper.inputInt("Enter computer ID: ");
        String name = InputHelper.inputString("Enter computer name: ");
        double hourlyRate = InputHelper.inputDouble("Enter hourly rate: ");

        Computer computer = new Computer(id, name, hourlyRate);
        computerRepository.addNew(computer);
        System.out.println("✅ New computer added successfully!");
    }

    // Update computer
    public void updateComputer() {
        int id = InputHelper.inputInt("Enter computer ID to update: ");
        Optional<Computer> computer = computerRepository.findById(id);

        if (computer.isEmpty()) {
            System.out.println("Computer not found!");
            return;
        }

        String name = InputHelper.inputString("New name (press Enter to skip): ");
        if (!name.isEmpty()) {
            computer.get().setName(name);
        }

        String rateInput = InputHelper.inputString("New hourly rate (press Enter to skip): ");
        if (!rateInput.isEmpty()) {
            try {
                computer.get().setHourlyRate(Double.parseDouble(rateInput));
            } catch (NumberFormatException e) {
                System.out.println("Invalid number format, hourly rate not updated.");
            }
        }

        computerRepository.update(computer.orElse(null));
        System.out.println("Computer updated successfully!");
    }

    // Delete computer
    public void deleteComputer() {
        int id = InputHelper.inputInt("Enter computer ID to delete: ");
        Optional<Computer> computer = computerRepository.findById(id);

        if (computer.isEmpty()) {
            System.out.println("Computer not found!");
            return;
        }

        computerRepository.delete(id);
        System.out.println("Computer deleted successfully!");
    }
}
