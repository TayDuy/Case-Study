package controller;

import model.User;
import model.UserRole;
import repository.UserRepository;
import util.InputHelper;

import java.util.List;
import java.util.Optional;

public class UserController {
    private final UserRepository userRepository = new UserRepository();

    // Add new user
    public void addUser() {
        int id = InputHelper.inputInt("Enter user ID: ");
        String username = InputHelper.inputString("Enter username: ");
        String password = InputHelper.inputString("Enter password: ");

        UserRole role = null;
        while (role == null) {
            String roleInput = InputHelper.inputString("Enter role (ADMIN / STAFF): ").toUpperCase();
            try {
                role = UserRole.valueOf(roleInput);
            } catch (IllegalArgumentException e) {
                System.out.println("Invalid role! Please enter again (ADMIN / STAFF).");
            }
        }

        User user = new User(id, username, password, role);
        userRepository.addNew(user);
        System.out.println("✅ User added successfully!");
    }

    // Update user
    public void updateUser() {
        int id = InputHelper.inputInt("Enter user ID to update: ");
        Optional<User> user = userRepository.findById(id);

        if (user.isEmpty()) {
            System.out.println("❌ User not found!");
            return;
        }

        String username = InputHelper.inputString("Enter new username (press Enter to skip): ");
        if (!username.isEmpty()) {
            user.get().setUsername(username);
        }

        String password = InputHelper.inputString("Enter new password (press Enter to skip): ");
        if (!password.isEmpty()) {
            user.get().setPassword(password);
        }

        String roleInput = InputHelper.inputString("Enter new role (ADMIN / STAFF, press Enter to skip): ");
        if (!roleInput.isEmpty()) {
            try {
                user.get().setRole(UserRole.valueOf(roleInput.toUpperCase()));
            } catch (IllegalArgumentException e) {
                System.out.println("Invalid role! User role not updated.");
            }
        }

        userRepository.update(user.orElse(null));
        System.out.println("✅ User updated successfully!");
    }

    // Delete user
    public void deleteUser() {
        int id = InputHelper.inputInt("Enter user ID to delete: ");
        Optional<User> user = userRepository.findById(id);

        if (user.isEmpty()) {
            System.out.println("❌ User not found!");
            return;
        }

        userRepository.delete(id);
        System.out.println("✅ User deleted successfully!");
    }

    // List all users
    public void listUsers() {
        List<User> users = userRepository.findAll();
        if (users.isEmpty()) {
            System.out.println("No users available.");
        } else {
            System.out.println("===== USER LIST =====");
            users.forEach(System.out::println);
        }
    }
}
