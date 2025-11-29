package hotelmanagementsystem;


public class StandardRoom extends Room {
    public StandardRoom(int roomNumber, double price) {
        super(roomNumber, "Standard", price);
    }

    @Override
    public String displayDetails() {
        return String.format("Standard Room #%d | Price: %.2f | Available: %s%s",
                roomNumber, getFinalPrice(), available ? "Yes" : "No",
                bookedBy != null ? " | Guest: " + bookedBy : "");
    }
}
