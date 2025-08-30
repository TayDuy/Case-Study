package view;

import controller.ServiceController;
import repository.ServiceRepository;

import java.util.Scanner;

public class ServiceView {
    private final ServiceController serviceController = new ServiceController(new ServiceRepository());

    public void showMenu() {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("\n===== QUẢN LÝ DỊCH VỤ =====");
            System.out.println("1. Hiển thị danh sách dịch vụ");
            System.out.println("2. Thêm dịch vụ mới");
            System.out.println("3. Cập nhật dịch vụ");
            System.out.println("4. Xóa dịch vụ");
            System.out.println("0. Quay lại");
            System.out.print("Chọn: ");

            int choice = sc.nextInt();
            sc.nextLine(); // tránh trôi lệnh
            switch (choice) {
                case 1 -> serviceController.showAll();
                case 2 -> serviceController.addService();
                case 3 -> serviceController.updateService();
                case 4 -> serviceController.deleteService();
                case 0 -> { return; }
                default -> System.out.println("❌ Lựa chọn không hợp lệ!");
            }
        }
    }
}

