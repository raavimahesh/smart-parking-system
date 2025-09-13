package project.smartparking.parking;

import project.smartparking.model.Vehicle;

public class ParkingSlot {
    private final int slotId;
    private final String vehicleType;
    private boolean isOccupied;
    private Vehicle vehicle;

    public ParkingSlot(int slotId, String vehicleType) {
        this.slotId = slotId;
        this.vehicleType = vehicleType;
        this.isOccupied = false;
    }

    public int getSlotId() {
        return slotId;
    }

    public String getVehicleType() {
        return vehicleType;
    }

    public boolean isOccupied() {
        return isOccupied;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public void parkVehicle(Vehicle vehicle) {
        this.vehicle = vehicle;
        this.isOccupied = true;
    }

    public void releaseSlot() {
        this.vehicle = null;
        this.isOccupied = false;
    }

    public String getLabel() {
        String prefix;
        switch (vehicleType) {
            case "Two-Wheeler": prefix = "2W"; break;
            case "Four-Wheeler": prefix = "4W"; break;
            case "Heavy Vehicle": prefix = "HW"; break;
            default: prefix = "S"; break;
        }
        return prefix + slotId;
    }

    public String displayInfo() {
        if (isOccupied) {
            return "Slot " + getLabel() + " | Type: " + vehicleType +
                    " | Status: Occupied | Vehicle: " + vehicle.getRegistrationNumber();
        } else {
            return "Slot " + getLabel() + " | Type: " + vehicleType + " | Status: Available";
        }
    }
}