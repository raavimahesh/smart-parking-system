package project.smartparking.parking;
import project.smartparking.model.Vehicle;
import project.smartparking.exception.SlotNotFoundException;
import project.smartparking.model.Vehicle;

import java.util.*;

public class ParkingManager {
    private final List<ParkingSlot> slots = new ArrayList<>();
    private final Map<Integer, ParkingSlot> occupiedSlots = new HashMap<>();

    public ParkingManager() {
        initializeSlots();
    }

    private void initializeSlots() {
        int id = 1;
        for (int i = 0; i < 10; i++) slots.add(new ParkingSlot(id++, "Four-Wheeler"));
        for (int i = 0; i < 10; i++) slots.add(new ParkingSlot(id++, "Two-Wheeler"));
        for (int i = 0; i < 5; i++) slots.add(new ParkingSlot(id++, "Heavy Vehicle"));
    }

    public int assignSlot(String vehicleType, Vehicle vehicle) throws SlotNotFoundException {
        for (ParkingSlot slot : slots) {
            if (!slot.isOccupied() && slot.getVehicleType().equalsIgnoreCase(vehicleType)) {
                slot.parkVehicle(vehicle); // Correct method to assign a vehicle to the slot
                occupiedSlots.put(slot.getSlotId(), slot);
                System.out.println("\n✅ Vehicle assigned to Slot ID: " + slot.getSlotId());
                System.out.println("Vehicle Type: " + vehicle.getType() + " | Number: " + vehicle.getRegistrationNumber());
                System.out.println("🕒 Entry Time: " + new Date(vehicle.getEntryTime()));
                System.out.println("🅿️ Please proceed to your slot. Thank you!");
                return slot.getSlotId(); // ✅ Returning slot ID
            }
        }
        throw new SlotNotFoundException("❌ No available slots for vehicle type: " + vehicleType);
    }

    public Bill releaseSlotAndGenerateBill(int slotId) throws SlotNotFoundException {
        ParkingSlot slot = occupiedSlots.get(slotId);
        if (slot != null && slot.isOccupied()) {
            Vehicle vehicle = slot.getVehicle();
            long exitTime = System.currentTimeMillis();
            long durationMs = exitTime - vehicle.getEntryTime();
            long hours = Math.max(1, durationMs / (1000 * 60 * 60));
            int fare = vehicle.getFarePerHour() * (int) hours;

            Bill bill = new Bill(vehicle.getRegistrationNumber(),
                    vehicle.getEntryTime(),
                    exitTime,
                    fare);

            slot.releaseSlot();
            occupiedSlots.remove(slotId);
            return bill;
        } else {
            throw new SlotNotFoundException("❌ Slot ID " + slotId + " is not occupied or doesn't exist.");
        }
    }

    public List<ParkingSlot> getSlots() {
        return slots;
    }

    public ParkingSlot getOccupiedSlot(int slotId) {
        return occupiedSlots.get(slotId);
    }

    public static class Bill {
        private final String vehicleNumber;
        private final long inTime;
        private final long outTime;
        private final int fare;

        public Bill(String vehicleNumber, long inTime, long outTime, int fare) {
            this.vehicleNumber = vehicleNumber;
            this.inTime = inTime;
            this.outTime = outTime;
            this.fare = fare;
        }

        public String getVehicleNumber() {
            return vehicleNumber;
        }

        public long getInTime() {
            return inTime;
        }

        public long getOutTime() {
            return outTime;
        }

        public int getFare() {
            return fare;
        }
    }
    public Vehicle releaseSlot(int slotId) {
        for (ParkingSlot slot : slots) {
            if (slot.getSlotId() == slotId && slot.isOccupied()) {
                Vehicle vehicle = slot.getVehicle();
                slot.releaseSlot();
                return vehicle;
            }
        }
        return null;
    }

    public void displayAvailableSlots() {
        System.out.println("\n📋 Available Slots:\n----------------------------------");
        for (ParkingSlot slot : slots) {
            if (!slot.isOccupied()) {
                System.out.println(slot.displayInfo());
            }
        }
        System.out.println("----------------------------------");
    }
}