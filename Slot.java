package dscapstone;

public class Slot {
	int id;
    boolean occupied;
    String vehicleId;
    long entryTime;

    Slot(int id) {
        this.id = id;
        this.occupied = false;
        this.vehicleId = null;
        this.entryTime = 0;
    }
}
