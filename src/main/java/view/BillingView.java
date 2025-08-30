package view;

import controller.BillingController;
import model.Computer;
import repository.ComputerRepository;
import util.InputHelper;

import java.util.Optional;
import java.util.Scanner;

public class BillingView {
    private final BillingController billingController = new BillingController();
    private final ComputerRepository computerRepository = new ComputerRepository();

    public void showMenu() {
        Scanner sc = new Scanner(System.in);
        System.out.println("\n===== TÍNH TIỀN / DỊCH VỤ =====");
        int computerId = InputHelper.inputInt("Nhập ID máy cần tính tiền: ");
        Optional<Computer> c = computerRepository.findById(computerId);

        if (c.isEmpty()) {
            System.out.println("❌ Không tìm thấy máy!");
            return;
        }

        billingController.createInvoice(c.orElse(null));
    }
}

