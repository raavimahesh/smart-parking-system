package project.smartparking.model;

public class TwoWheeler extends Vehicle {
    public TwoWheeler(String registrationNumber) {
        super(registrationNumber);
    }

    public String getType() {
        return "Two-Wheeler";
    }
    public int getFarePerHour() { return 10; }
}