package repository;

import model.Computer;
import util.FileUtils;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class ComputerRepository implements Workrable<Computer> {
    private List<Computer> computers = new ArrayList<>();
    private final String filePath = "data/computers.csv";

    public ComputerRepository() {
        loadFromFile();
    }

    @Override
    public void addNew(Computer computer) {
        computers.add(computer);
        saveToFile();
    }

    @Override
    public void update(Computer computer) {
        for (int i = 0; i < computers.size(); i++) {
            if (computers.get(i).getId() == computer.getId()) {
                computers.set(i, computer);
                return;
            }
        }
    }

    @Override
    public void delete(int id) {
        computers.removeIf(c -> c.getId() == id);
        saveToFile();
    }

    @Override
    public List<Computer> findAll() {
        return new ArrayList<>(computers);
    }

    @Override
    public Optional<Computer> findById(int id) {
        return computers.stream()
                .filter(c -> c.getId() == id)
                .findFirst();
    }

    // Hàm mở rộng: tìm theo tên máy
    public Optional<Computer> findByName(String name) {
        return computers.stream()
                .filter(c -> c.getName().equalsIgnoreCase(name))
                .findFirst();
    }

    private void loadFromFile() {
        List<String> lines = FileUtils.readFromFile(filePath);
        computers.clear();
        for (String line : lines) {
            String[] parts = line.split(",");
            if (parts.length == 3) {
                try {
                    int id = Integer.parseInt(parts[0].trim());
                    String name = parts[1].trim();
                    double hourlyRate = Double.parseDouble(parts[2].trim());

                    computers.add(new Computer(id, name, hourlyRate));
                } catch (NumberFormatException e) {
                    System.out.println("Error parsing data: " + line);
                }
            }
        }
    }

    private void saveToFile() {
        List<String> lines = new ArrayList<>();
        for (Computer c : computers) {
            lines.add(c.getId() + "," + c.getName() + "," + c.getHourlyRate());
        }
        FileUtils.writeToFile(filePath, lines);
    }
}

