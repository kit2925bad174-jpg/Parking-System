package dscapstone;
import java.util.*;
import java.text.SimpleDateFormat;
public class ParkingSystem {
	private List<Slot> slots = new ArrayList<>();
    private int pointer = 0;
    private Set<String> activeVehicles = new HashSet<>();
    private String formatTime(long timeMillis) {
        SimpleDateFormat sdf = new SimpleDateFormat("dd-MMM-yyyy HH:mm:ss");
        return sdf.format(new Date(timeMillis));
    }
    public void addSlot() {
        slots.add(new Slot(slots.size()));
        System.out.println("Slot added.");
    }
    public void removeSlot() {
        if (slots.isEmpty()) {
            System.out.println("No slots to remove.");
            return;
        }
        slots.remove(slots.size() - 1);
        System.out.println("Slot removed.");
    }
    private boolean isValidVehicle(String vehicleId) {
        return vehicleId.matches("TN-[0-9]{2}-[A-Z]{2}-[0-9]{4}");
    }

    public void parkVehicle(String vehicleId) {
        if (!isValidVehicle(vehicleId)) {
            System.out.println("Invalid vehicle number format!");
            return;
        }

        if (activeVehicles.contains(vehicleId)) {
            System.out.println("Vehicle already parked!");
            return;
        }

        if (slots.isEmpty()) {
            System.out.println("No slots available.");
            return;
        }

        int n = slots.size();
        int scanned = 0;
        boolean parked = false;

        while (scanned < n) {

            if (!slots.get(pointer).occupied) {
                slots.get(pointer).occupied = true;
                slots.get(pointer).vehicleId = vehicleId;
                slots.get(pointer).entryTime = System.currentTimeMillis();
                activeVehicles.add(vehicleId);
                System.out.println("Vehicle parked at slot: " + pointer);

                pointer = (pointer + 1) % n; 
                parked = true;
                break;
            }

            pointer = (pointer + 1) % n;
            scanned++;
        }

        if (!parked) {
            System.out.println("No slot available (all slots full).");
        }
    }

    public void removeVehicle(String vehicleId) {

        for (Slot s : slots) {
            if (s.occupied && s.vehicleId.equals(vehicleId)) {
                long exitTime = System.currentTimeMillis();
                long durationMs = exitTime - s.entryTime;
                long minutes = durationMs / (1000 * 60);
                long fee = 0;
                if (minutes > 60) {
                    long billableMinutes = minutes - 60;
                    long hours = (long) Math.ceil(billableMinutes / 60.0);
                    fee = hours * 10;
                }
                System.out.println("\nVehicle removed.");
                System.out.println("Entry Time: " + formatTime(s.entryTime));
                System.out.println("Exit Time  : " + formatTime(exitTime));
                System.out.println("Total time: " + minutes + " minute(s)");
                System.out.println("Parking fee: ₹" + fee);
                s.occupied = false;
                s.vehicleId = null;
                s.entryTime = 0;
                activeVehicles.remove(vehicleId);
                return;
            }
        }
        System.out.println("Vehicle not found.");
    }
    public void display() {
        System.out.println("\n--- Parking Slots ---");
        for (Slot s : slots) {
            System.out.println("Slot " + s.id + " -> " +
                    (s.occupied ? "Occupied (" + s.vehicleId + ")" : "Free"));
        }
    }
}