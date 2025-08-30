package view;

import controller.UserController;

import java.util.Scanner;

public class UserView {
    private final UserController userController = new UserController();

    public void showMenu() {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("\n===== QUẢN LÝ USER =====");
            System.out.println("1. Hiển thị danh sách user");
            System.out.println("2. Thêm user");
            System.out.println("3. Cập nhật user");
            System.out.println("4. Xóa user");
            System.out.println("0. Quay lại");
            System.out.print("Chọn: ");

            int choice = sc.nextInt();
            switch (choice) {
                case 1 -> userController.listUsers();
                case 2 -> userController.addUser();
                case 3 -> userController.updateUser();
                case 4 -> userController.deleteUser();
                case 0 -> { return; }
                default -> System.out.println("❌ Lựa chọn không hợp lệ!");
            }
        }
    }
}
