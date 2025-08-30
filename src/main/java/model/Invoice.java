package model;

import java.util.ArrayList;
import java.util.List;

public class Invoice {
    private int id;
    private Computer computer;
    private User user;
    private List<Service> services;
    private double totalAmount;

    public Invoice() {
    }

    public Invoice(int id, Computer computer, User user, List<Service> services) {
        this.id = id;
        this.computer = computer;
        this.user = user;
        this.services = (services != null) ? services : new ArrayList<>();
        calculateTotalAmount();
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Computer getComputer() {
        return computer;
    }

    public void setComputer(Computer computer) {
        this.computer = computer;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public List<Service> getServices() {
        return services;
    }

    public void setServices(List<Service> services) {
        this.services = (services != null) ? services : new ArrayList<>();
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }

    public void calculateTotalAmount() {
        double usageFee = (computer != null) ? computer.calculateUsageFee() : 0;
        double serviceFee = 0;

        if (services != null) {
            for (Service s : services) {
                serviceFee += s.getPrice();
            }
        }
        this.totalAmount = usageFee + serviceFee;
    }


    @Override
    public String toString() {
        String computerName = (computer != null) ? computer.getName() : "N/A";
        String username = (user != null) ? user.getUsername() : "N/A";

        return "Invoice{" +
                "id=" + id +
                ", computer=" + computerName +
                ", user=" + username +
                ", services=" + (services != null ? services.size() : 0) +
                ", totalAmount=" + totalAmount +
                '}';
    }
}
