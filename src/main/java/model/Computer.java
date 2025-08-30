package model;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Computer {
    private int id;
    private String name;
    private Status status;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private double hourlyRate;
    private List<Service> servicesUsed = new ArrayList<>();

    public Computer(int id, String name, double hourlyRate) {
        this.id = id;
        this.name = name;
        this.hourlyRate = hourlyRate;
        this.status = Status.OFFLINE;
        this.servicesUsed = new ArrayList<>();
    }

    public Computer(int id, String name, Status status, LocalDateTime startTime,
                    LocalDateTime endTime, double hourlyRate, List<Service> servicesUsed) {
        this.id = id;
        this.name = name;
        this.status = status;
        this.startTime = startTime;
        this.endTime = endTime;
        this.hourlyRate = hourlyRate;
        this.servicesUsed = servicesUsed;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public LocalDateTime getStartTime() {
        return startTime;
    }

    public void setStartTime(LocalDateTime startTime) {
        this.startTime = startTime;
    }

    public LocalDateTime getEndTime() {
        return endTime;
    }

    public void setEndTime(LocalDateTime endTime) {
        this.endTime = endTime;
    }

    public double getHourlyRate() {
        return hourlyRate;
    }

    public void setHourlyRate(double hourlyRate) {
        this.hourlyRate = hourlyRate;
    }

    public List<Service> getServicesUsed() {
        return servicesUsed;
    }

    public void setServicesUsed(List<Service> servicesUsed) {
        this.servicesUsed = servicesUsed;
    }

    //set máy bật
    public void setOnline(){
        this.status = Status.ONLINE;
        this.startTime = LocalDateTime.now();
        this.endTime = null;
        this.servicesUsed.clear();
    }

    //set tắt máy tính
    public void setOffline(){
        this.status = Status.OFFLINE;
        this.endTime = LocalDateTime.now();
    }

    //Thêm dịch vụ vào máy
    public void addService(Service service){
        servicesUsed.add(service);
    }

    //Tính tiền giờ
    public double calculateUsageFee(){
        if(startTime == null || endTime == null){
            return 0;
        }
        LocalDateTime effectiveEnd = (endTime != null) ? endTime : LocalDateTime.now();
        long minutes = Duration.between(startTime, endTime).toMinutes();
        if(minutes < 0) return 0;
        return (minutes / 60.0) * hourlyRate;
    }

    //Tính tổng tiền dịch vụ của một máy tính
    public double calculateTotalServiceFee(){
        if(servicesUsed == null){
            return 0;
        }
        double total = 0;
        for (Service service : servicesUsed) {
            total += service.getPrice();
        }
        return total;
    }

    //Tính tổng tiền của một máy tính phải thanh toán
    public double calculateTotalFee(){
        return calculateUsageFee() + calculateTotalServiceFee();
    }

    @Override
    public String toString() {
        return "Computer{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", status=" + status +
                ", hourlyRate=" + hourlyRate +
                ", servicesUsed=" + servicesUsed.size() +
                '}';
    }
}
