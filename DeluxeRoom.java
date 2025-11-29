package hotelmanagementsystem;


public class DeluxeRoom extends Room {
    public DeluxeRoom(int roomNumber, double price) {
        super(roomNumber, "Deluxe", price);
    }

    /** Example polymorphism: breakfast/service fee included (+10%). */
    @Override
    public double getFinalPrice() {
        return Math.round(basePrice * 1.10 * 100.0) / 100.0;
    }

    @Override
    public String displayDetails() {
        return String.format("Deluxe Room #%d | Breakfast Included | Price: %.2f | Available: %s%s",
                roomNumber, getFinalPrice(), available ? "Yes" : "No",
                bookedBy != null ? " | Guest: " + bookedBy : "");
    }
}
