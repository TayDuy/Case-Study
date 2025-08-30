package util;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

public class FileUtils {

    // Đọc file trả về List<String>, mỗi dòng là 1 phần tử
    public static List<String> readFromFile(String filePath) {
        List<String> lines = new ArrayList<>();
        try {
            if (!Files.exists(Paths.get(filePath))) {
                return lines; // file chưa tồn tại thì trả về list rỗng
            }
            lines = Files.readAllLines(Paths.get(filePath));
        } catch (IOException e) {
            System.err.println("Lỗi đọc file [" + filePath + "]: " + e.getMessage());
        }
        return lines;
    }

    // Ghi list dòng vào file (ghi đè)
    public static void writeToFile(String filePath, List<String> lines) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(filePath))) {
            for (String line : lines) {
                bw.write(line);
                bw.newLine();
            }
        } catch (IOException e) {
            System.err.println("Lỗi ghi file [" + filePath + "]: " + e.getMessage());
        }
    }

    // Ghi thêm vào file (append)
    public static void appendToFile(String filePath, String line) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(filePath, true))) {
            bw.write(line);
            bw.newLine();
        } catch (IOException e) {
            System.err.println("Lỗi ghi file (append) [" + filePath + "]: " + e.getMessage());
        }
    }

    // Xóa file
    public static void deleteFile(String filePath) {
        try {
            Files.deleteIfExists(Paths.get(filePath));
        } catch (IOException e) {
            System.err.println("Lỗi xóa file [" + filePath + "]: " + e.getMessage());
        }
    }

    // Tạo file rỗng nếu chưa tồn tại
    public static void createEmptyFile(String filePath) {
        try {
            if (!Files.exists(Paths.get(filePath))) {
                Files.createFile(Paths.get(filePath));
            }
        } catch (IOException e) {
            System.err.println("Lỗi tạo file [" + filePath + "]: " + e.getMessage());
        }
    }
}
