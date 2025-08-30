package view;

import controller.ComputerController;
import util.InputHelper;

import java.util.Scanner;

public class ComputerView {
    private final ComputerController computerController = new ComputerController();

    public void showMenu() {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("\n===== QUẢN LÝ MÁY =====");
            System.out.println("1. Hiển thị danh sách máy");
            System.out.println("2. Thêm máy mới");
            System.out.println("3. Cập nhật máy");
            System.out.println("4. Xóa máy");
            System.out.println("0. Quay lại");
            System.out.print("Chọn: ");

            int choice = sc.nextInt();
            switch (choice) {
                case 1 -> computerController.listComputers();
                case 2 -> computerController.addComputer();
                case 3 -> computerController.updateComputer();
                case 4 -> computerController.deleteComputer();
                case 0 -> { return; }
                default -> System.out.println("❌ Lựa chọn không hợp lệ!");
            }
        }
    }
}

