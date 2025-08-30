package repository;

import model.Service;
import util.FileUtils;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class ServiceRepository implements Workrable<Service> {
    private List<Service> services = new ArrayList<>();
    private final String filePath = "data/services.csv";

    public ServiceRepository() {
        loadFromFile();
    }

    @Override
    public void addNew(Service service) {
        services.add(service);
        saveToFile();
    }

    @Override
    public void update(Service service) {
        for (int i = 0; i < services.size(); i++) {
            if (services.get(i).getId() == service.getId()) {
                services.set(i, service);
                saveToFile();
                return;
            }
        }
    }

    @Override
    public void delete(int id) {
        services.removeIf(s -> s.getId() == id);
        saveToFile();
    }

    @Override
    public List<Service> findAll() {
        return new ArrayList<>(services);
    }

    @Override
    public Optional<Service> findById(int id) {
        return services.stream()
                .filter(s -> s.getId() == id)
                .findFirst();
    }

    // Thêm method riêng cho Service
    public Optional<Service> findByName(String name) {
        return services.stream()
                .filter(s -> s.getName().equalsIgnoreCase(name))
                .findFirst();
    }

    private void loadFromFile() {
        List<String> lines = FileUtils.readFromFile(filePath);
        services.clear();
        for (String line : lines) {
            String[] parts = line.split(",");
            if (parts.length == 3) {
                try {
                    int id = Integer.parseInt(parts[0].trim());
                    String name = parts[1].trim();
                    double price = Double.parseDouble(parts[2].trim());
                    services.add(new Service(id, name, price));
                } catch (NumberFormatException e) {
                    System.out.println("Error parsing data: " + line);
                }
            }
        }
    }

    private void saveToFile() {
        List<String> lines = new ArrayList<>();
        for (Service s : services) {
            lines.add(s.getId() + "," + s.getName() + "," + s.getPrice());
        }
        FileUtils.writeToFile(filePath, lines);
    }
}
