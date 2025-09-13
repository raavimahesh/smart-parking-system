package project.smartparking.model;

public class FourWheeler extends Vehicle {
    public FourWheeler(String registrationNumber) {
        super(registrationNumber);
    }

    public String getType() { return "Four-Wheeler"; }
    public int getFarePerHour() { return 20; }
}