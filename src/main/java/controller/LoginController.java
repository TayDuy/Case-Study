package controller;

import model.User;
import repository.UserRepository;

public class LoginController {
    private final UserRepository userRepository;

    // Khởi tạo repository
    public LoginController() {
        this.userRepository = new UserRepository();
    }

    // Hàm login nhận vào username & password
    public User login(String username, String password) {
        for (User user : userRepository.findAll()) {
            if (user.getUsername().equals(username) && user.getPassword().equals(password)) {
                return user;
            }
        }
        return null; // Không tìm thấy
    }
}
