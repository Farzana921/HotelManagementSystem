package hotelmanagementsystem;

import java.util.Scanner;

public class ConsoleMain {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Hotel hotel = new Hotel();

        while (true) {
            System.out.println("\n🏨 HOTEL MANAGEMENT MENU");
            System.out.println("1. Show all rooms");
            System.out.println("2. Show available rooms");
            System.out.println("3. Book by room #");
            System.out.println("4. Book by type");
            System.out.println("5. Book by type ≤ price");
            System.out.println("6. Cancel booking");
            System.out.println("7. Show booked rooms");
            System.out.println("8. Search booking by guest name");
            System.out.println("9. Exit");
            System.out.print("Choose option: ");
            int choice = Integer.parseInt(sc.nextLine().trim());

            try {
                switch (choice) {
                    case 1 -> System.out.println(hotel.formatRooms(hotel.getAllRooms()));
                    case 2 -> System.out.println(hotel.formatRooms(hotel.getAvailableRooms()));
                    case 3 -> {
                        System.out.print("Room #: "); int rn = Integer.parseInt(sc.nextLine());
                        System.out.print("Name: "); String n = sc.nextLine();
                        System.out.print("Phone: "); String p = sc.nextLine();
                        System.out.println(hotel.bookRoom(rn, new Guest(n,p)));
                    }
                    case 4 -> {
                        System.out.print("Type (Standard/Deluxe/Suite): "); String t = sc.nextLine();
                        System.out.print("Name: "); String n = sc.nextLine();
                        System.out.print("Phone: "); String p = sc.nextLine();
                        System.out.println(hotel.bookRoom(t, new Guest(n,p)));
                    }
                    case 5 -> {
                        System.out.print("Type: "); String t = sc.nextLine();
                        System.out.print("Max price: "); double cap = Double.parseDouble(sc.nextLine());
                        System.out.print("Name: "); String n = sc.nextLine();
                        System.out.print("Phone: "); String p = sc.nextLine();
                        System.out.println(hotel.bookRoom(t, cap, new Guest(n,p)));
                    }
                    case 6 -> {
                        System.out.print("Room #: "); int rn = Integer.parseInt(sc.nextLine());
                        System.out.println(hotel.cancelBooking(rn));
                    }
                    case 7 -> System.out.println(hotel.formatRooms(hotel.getBookedRooms()));
                    case 8 -> {
                        System.out.print("Guest name: "); String g = sc.nextLine();
                        System.out.println(hotel.formatRooms(hotel.findByGuestName(g)));
                    }
                    case 9 -> { System.out.println("Goodbye 👋"); return; }
                    default -> System.out.println("Invalid option.");
                }
            } catch (Exception ex) {
                System.out.println("Error: " + ex.getMessage());
            }
        }
    }
}
