package repository;

import model.Invoice;
import util.FileUtils;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class InvoiceRepository implements Workrable<Invoice> {
    private List<Invoice> invoices = new ArrayList<>();
    private final String filePath = "data/invoices.csv";

    public InvoiceRepository() {
        loadFromFile();
    }

    @Override
    public void addNew(Invoice invoice) {
        invoices.add(invoice);
        saveToFile();
    }

    @Override
    public void update(Invoice invoice) {
        for (int i = 0; i < invoices.size(); i++) {
            if (invoices.get(i).getId() == invoice.getId()) {
                invoices.set(i, invoice);
                saveToFile();
                return;
            }
        }
    }

    @Override
    public void delete(int id) {
        invoices.removeIf(inv -> inv.getId() == id);
        saveToFile();
    }

    @Override
    public List<Invoice> findAll() {
        return new ArrayList<>(invoices);
    }

    @Override
    public Optional<Invoice> findById(int id) {
        return invoices.stream()
                .filter(inv -> inv.getId() == id)
                .findFirst();
    }

    // Hàm mở rộng: tìm invoice theo userId
    public List<Invoice> findByUserId(int userId) {
        return invoices.stream()
                .filter(inv -> inv.getUser() != null && inv.getUser().getId() == userId)
                .toList();
    }

    // Hàm mở rộng: tìm invoice theo computerId
    public List<Invoice> findByComputerId(int computerId) {
        return invoices.stream()
                .filter(inv -> inv.getComputer() != null && inv.getComputer().getId() == computerId)
                .toList();
    }

    // ===== File handling =====
    private void loadFromFile() {
        List<String> lines = FileUtils.readFromFile(filePath);
        invoices.clear();
        for (String line : lines) {
            String[] parts = line.split(",");
            if (parts.length == 4) {
                int id = Integer.parseInt(parts[0].trim());
                int userId = Integer.parseInt(parts[1].trim());
                int computerId = Integer.parseInt(parts[2].trim());
                double totalAmount = Double.parseDouble(parts[3].trim());

                Invoice invoice = new Invoice();
                invoice.setId(id);
                invoice.setTotalAmount(totalAmount);
                // User/Computer chỉ set id, controller/service sẽ join sau
                if (invoice.getUser() != null) invoice.getUser().setId(userId);
                if (invoice.getComputer() != null) invoice.getComputer().setId(computerId);

                invoices.add(invoice);
            }
        }
    }

    private void saveToFile() {
        List<String> lines = new ArrayList<>();
        for (Invoice inv : invoices) {
            int userId = (inv.getUser() != null) ? inv.getUser().getId() : -1;
            int computerId = (inv.getComputer() != null) ? inv.getComputer().getId() : -1;
            lines.add(inv.getId() + "," + userId + "," + computerId + "," + inv.getTotalAmount());
        }
        FileUtils.writeToFile(filePath, lines);
    }
}