package hotelmanagementsystem;


public class Room {
    protected final int roomNumber;
    protected final String roomType;
    protected double basePrice;
    protected boolean available;
    protected Guest bookedBy;

    public Room(int roomNumber, String roomType, double basePrice) {
        if (roomNumber <= 0) throw new IllegalArgumentException("Invalid room number");
        if (basePrice < 0) throw new IllegalArgumentException("Invalid price");
        this.roomNumber = roomNumber;
        this.roomType = roomType;
        this.basePrice = basePrice;
        this.available = true;
        this.bookedBy = null;
    }

    public boolean isAvailable() { return available; }
    public int getRoomNumber() { return roomNumber; }
    public String getRoomType() { return roomType; }
    public double getBasePrice() { return basePrice; }
    public Guest getBookedBy() { return bookedBy; }

    /** Overridable pricing hook for polymorphism. */
    public double getFinalPrice() { return basePrice; }

    public void bookRoom(Guest guest) {
        if (!available) throw new IllegalStateException("Room already booked");
        this.available = false;
        this.bookedBy = guest;
    }

    public void cancelBooking() {
        this.available = true;
        this.bookedBy = null;
    }

    /** Polymorphic display — subclasses override for extra details. */
    public String displayDetails() {
        return String.format("Room #%d | %s | Price: %.2f | Available: %s%s",
                roomNumber, roomType, getFinalPrice(), available ? "Yes" : "No",
                bookedBy != null ? " | Guest: " + bookedBy : "");
    }
}
