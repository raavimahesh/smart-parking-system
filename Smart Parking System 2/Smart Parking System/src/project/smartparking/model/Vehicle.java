package project.smartparking.model;

public abstract class Vehicle {
    private final String registrationNumber;
    private final long entryTime;

    public Vehicle(String registrationNumber) {
        String formattedNumber = registrationNumber.toUpperCase();
        if (!formattedNumber.matches("^[A-Z]{2}[0-9]{2}[A-Z]{2}[0-9]{4}$")) {
            throw new IllegalArgumentException("❌ Invalid registration number. Format must be like TS09AP8900.");
        }
        this.registrationNumber = formattedNumber;
        this.entryTime = System.currentTimeMillis();
    }

    public String getRegistrationNumber() {
        return registrationNumber;
    }

    public long getEntryTime() {
        return entryTime;
    }

    public abstract String getType();
    public abstract int getFarePerHour();
}