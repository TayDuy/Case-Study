package util;

import java.util.Scanner;

public class InputHelper {
    private static final Scanner scanner = new Scanner(System.in);

    // Nhập chuỗi, không cho rỗng
    public static String inputString(String message) {
        while (true) {
            System.out.print(message);
            String input = scanner.nextLine().trim();
            if (!input.isEmpty()) {
                return input;
            }
            System.out.println("Cannot be left blank, please re-enter!");
        }
    }

    // Nhập số nguyên
    public static int inputInt(String message) {
        while (true) {
            try {
                System.out.print(message);
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid integer!");
            }
        }
    }

    // Nhập số nguyên có giới hạn min-max
    public static int inputInt(String message, int min, int max) {
        while (true) {
            int value = inputInt(message);
            if (value >= min && value <= max) {
                return value;
            }
            System.out.printf("Value must be in the range [%d - %d]. Re-enter!%n", min, max);
        }
    }

    // Nhập số thực
    public static double inputDouble(String message) {
        while (true) {
            try {
                System.out.print(message);
                return Double.parseDouble(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid real number!");
            }
        }
    }

    // Nhập số thực có giới hạn min-max
    public static double inputDouble(String message, double min, double max) {
        while (true) {
            double value = inputDouble(message);
            if (value >= min && value <= max) {
                return value;
            }
            System.out.printf("Value must be in the range [%.2f - %.2f]. Re-enter!%n", min, max);
        }
    }
}
