package repository;

import model.User;
import model.UserRole;
import util.FileUtils;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class UserRepository implements Workrable<User>{
    private final String filePath = "data/users.csv";
    private List<User> users = new ArrayList<>();

    public UserRepository() {
        loadFromFile();
    }

    @Override
    public void addNew(User user) {
        users.add(user);
        saveToFile();
    }

    @Override
    public void update(User user) {
        for (int i = 0; i < users.size(); i++) {
            if (users.get(i).getId() == user.getId()) {
                users.set(i, user);
                saveToFile();
                return;
            }
        }
    }

    @Override
    public void delete(int id) {
        users.removeIf(u -> u.getId() == id);
        saveToFile();
    }

    @Override
    public List<User> findAll() {
        return new ArrayList<>(users);
    }

    @Override
    public Optional<User> findById(int id) {
        return users.stream().filter(u -> u.getId() == id).findFirst();
    }

    // thêm hàm riêng cho User
    public Optional<User> findByUsername(String username) {
        return users.stream()
                .filter(u -> u.getUsername().equalsIgnoreCase(username))
                .findFirst();
    }

    // ===== File handling =====
    private void loadFromFile() {
        List<String> lines = FileUtils.readFromFile(filePath);
        users.clear();
        for (String line : lines) {
            String[] parts = line.split(",");
            if (parts.length == 4) {
                try {
                    int id = Integer.parseInt(parts[0].trim());
                    String username = parts[1].trim();
                    String password = parts[2].trim();
                    UserRole role = UserRole.valueOf(parts[3].trim().toUpperCase());
                    users.add(new User(id, username, password, role));
                } catch (Exception e) {
                    System.out.println("Error parsing user data:" + line);
                }
            }
        }
    }

    private void saveToFile() {
        List<String> lines = new ArrayList<>();
        for (User user : users) {
            lines.add(user.getId() + "," +
                    user.getUsername() + "," +
                    user.getPassword() + "," +
                    user.getRole());
        }
        FileUtils.writeToFile(filePath, lines);
    }
}
