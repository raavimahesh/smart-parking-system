package project.smartparking.model;

public class HeavyVehicle extends Vehicle {
    public HeavyVehicle(String registrationNumber) {
        super(registrationNumber);
    }

    public String getType() { return "Heavy Vehicle"; }
    public int getFarePerHour() { return 30; }
}