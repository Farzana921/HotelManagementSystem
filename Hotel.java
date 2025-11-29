package hotelmanagementsystem;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;

public class Hotel {
    private final ArrayList<Room> rooms;

    public Hotel() {
        rooms = new ArrayList<>();
        // Seed data
        rooms.add(new StandardRoom(101, 300.0));
        rooms.add(new DeluxeRoom(102, 500.0));
        rooms.add(new SuiteRoom(103, 900.0));
        rooms.add(new StandardRoom(104, 350.0));
        rooms.add(new DeluxeRoom(105, 550.0));
    }

    // Query helpers 
    public List<Room> getAllRooms() { return List.copyOf(rooms); }

    public List<Room> getAvailableRooms() {
        return rooms.stream().filter(Room::isAvailable).collect(Collectors.toList());
    }

    public List<Room> getBookedRooms() {
        return rooms.stream().filter(r -> !r.isAvailable()).collect(Collectors.toList());
    }

    public Room findByRoomNumber(int roomNumber) {
        return rooms.stream().filter(r -> r.getRoomNumber() == roomNumber).findFirst().orElse(null);
    }

    public List<Room> findByType(String type) {
        String t = type.toLowerCase(Locale.ROOT);
        return rooms.stream().filter(r -> r.getRoomType().toLowerCase(Locale.ROOT).equals(t)).collect(Collectors.toList());
    }

    public List<Room> findByGuestName(String guestName) {
        String g = guestName.toLowerCase(Locale.ROOT);
        return rooms.stream().filter(r ->
                !r.isAvailable() && r.getBookedBy() != null &&
                r.getBookedBy().getName().toLowerCase(Locale.ROOT).equals(g))
            .collect(Collectors.toList());
    }

    // ---------- Method overloading for booking ----------
    public String bookRoom(int roomNumber, Guest guest) {
        Room r = findByRoomNumber(roomNumber);
        if (r == null) return "❌ Room not found.";
        if (!r.isAvailable()) return "❌ Room already booked.";
        r.bookRoom(guest);
        return "✅ Room #" + roomNumber + " booked for " + guest.getName();
    }

    public String bookRoom(String roomType, Guest guest) {
        for (Room r : rooms) {
            if (r.getRoomType().equalsIgnoreCase(roomType) && r.isAvailable()) {
                r.bookRoom(guest);
                return "✅" + r.getRoomType() + " #" + r.getRoomNumber() + " booked for " + guest.getName();
            }
        }
        return "❌ No available " + roomType + " rooms.";
    }

    /** Overloaded: by type and max price (final price considered). */
    public String bookRoom(String roomType, double maxFinalPrice, Guest guest) {
        for (Room r : rooms) {
            if (r.getRoomType().equalsIgnoreCase(roomType) && r.isAvailable() && r.getFinalPrice() <= maxFinalPrice) {
                r.bookRoom(guest);
                return "✅ " + r.getRoomType() + " #" + r.getRoomNumber() + " (≤ " + maxFinalPrice + ") booked for " + guest.getName();
            }
        }
        return "❌ No available " + roomType + " at or below " + maxFinalPrice;
    }

    public String cancelBooking(int roomNumber) {
        Room r = findByRoomNumber(roomNumber);
        if (r == null) return "❌ Room not found.";
        if (r.isAvailable()) return "❌ Room is not currently booked.";
        String guestStr = r.getBookedBy().toString();
        r.cancelBooking();
        return "🔁 Booking canceled for " + guestStr + " (Room #" + roomNumber + ")";
    }

    // ---------- Formatting helpers for console or GUI ----------
    public String formatRooms(List<Room> list) {
        if (list.isEmpty()) return "(no rooms)";
        StringBuilder sb = new StringBuilder();
        for (Room r : list) sb.append(r.displayDetails()).append(System.lineSeparator());
        return sb.toString();
    }

    // ---------- Array-of-objects requirement ----------
    /** Returns an array copy to explicitly demonstrate arrays of objects. */
    public Room[] toArray() {
        return rooms.toArray(new Room[0]);
    }
}
