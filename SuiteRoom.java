package hotelmanagementsystem;


public class SuiteRoom extends Room {
    public SuiteRoom(int roomNumber, double price) {
        super(roomNumber, "Suite", price);
    }

    /** Example polymorphism: luxury surcharge (+20%). */
    @Override
    public double getFinalPrice() {
        return Math.round(basePrice * 1.20 * 100.0) / 100.0;
    }

    @Override
    public String displayDetails() {
        return String.format("Suite Room #%d | Luxury Service | Price: %.2f | Available: %s%s",
                roomNumber, getFinalPrice(), available ? "Yes" : "No",
                bookedBy != null ? " | Guest: " + bookedBy : "");
    }
}
