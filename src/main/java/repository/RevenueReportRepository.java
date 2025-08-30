package repository;

import model.RevenueReport;
import util.FileUtils;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class RevenueReportRepository implements Workrable<RevenueReport> {
    private List<RevenueReport> reports = new ArrayList<>();
    private final String filePath = "data/revenue_reports.csv";

    public RevenueReportRepository() {
        loadFromFile();
    }

    @Override
    public void addNew(RevenueReport report) {
        reports.add(report);
        saveToFile();
    }

    @Override
    public void update(RevenueReport report) {
        for (int i = 0; i < reports.size(); i++) {
            if (reports.get(i).getDate().equals(report.getDate())) {
                reports.set(i, report);
                saveToFile();
                return;
            }
        }
    }

    @Override
    public void delete(int id) {
        if (id >= 0 && id < reports.size()) {
            reports.remove(id);
            saveToFile();
        }
    }

    public void deleteByDate(LocalDate date) {
        reports.removeIf(r -> r.getDate().toLocalDate().equals(date));
        saveToFile();
    }

    @Override
    public List<RevenueReport> findAll() {
        return new ArrayList<>(reports);
    }

    @Override
    public Optional<RevenueReport> findById(int id) {
        if (id >= 0 && id < reports.size()) {
            return Optional.of(reports.get(id));
        }
        return Optional.empty();
    }

    // Hàm mở rộng: tìm report theo ngày
    public Optional<RevenueReport> findByDate(LocalDate date) {
        return reports.stream()
                .filter(r -> r.getDate().toLocalDate().equals(date))
                .findFirst();
    }

    // ===== File handling =====
    private void loadFromFile() {
        List<String> lines = FileUtils.readFromFile(filePath);
        reports.clear();
        for (String line : lines) {
            String[] parts = line.split(",");
            // CSV format: yyyy-MM-dd,totalRevenue
            if (parts.length == 2) {
                LocalDate date = LocalDate.parse(parts[0].trim());
                double totalRevenue = Double.parseDouble(parts[1].trim());

                RevenueReport report = new RevenueReport();
                report.setDate(date.atStartOfDay());
                report.setTotalRevenue(totalRevenue);

                reports.add(report);
            }
        }
    }

    private void saveToFile() {
        List<String> lines = new ArrayList<>();
        for (RevenueReport r : reports) {
            lines.add(r.getDate().toLocalDate() + "," + r.getTotalRevenue());
        }
        FileUtils.writeToFile(filePath, lines);
    }
}

