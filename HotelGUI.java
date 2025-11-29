package hotelmanagementsystem;


import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class HotelGUI extends JFrame {
    private final Hotel hotel;
    private final JTable table;
    private final DefaultTableModel model;

    private final JTextField tfName = new JTextField();
    private final JTextField tfPhone = new JTextField();
    private final JComboBox<String> cbType = new JComboBox<>(new String[]{"Standard", "Deluxe", "Suite"});
    private final JTextField tfRoomNumber = new JTextField();
    private final JTextField tfMaxPrice = new JTextField();

    private final JTextArea logArea = new JTextArea(6, 30);

    public HotelGUI() {
        this.hotel = new Hotel();

        setTitle("Hotel Management System");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(900, 600);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(12, 12));

        // ------- Table -------
        model = new DefaultTableModel(new Object[]{"#","Type","Base Price","Final Price","Available","Guest"}, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        table = new JTable(model);
        table.setFillsViewportHeight(true);
        add(new JScrollPane(table), BorderLayout.CENTER);

        // ------- Controls panel -------
        JPanel form = new JPanel(new GridLayout(2, 1, 8, 8));
        form.add(buildBookingPanel());
        form.add(buildActionsPanel());
        add(form, BorderLayout.NORTH);

        // ------- Log area -------
        logArea.setEditable(false);
        add(new JScrollPane(logArea), BorderLayout.SOUTH);

        refreshTable(hotel.getAllRooms());
    }

    private JPanel buildBookingPanel() {
        JPanel p = new JPanel(new GridLayout(2, 6, 8, 8));
        p.setBorder(BorderFactory.createTitledBorder("Booking Inputs"));

        p.add(new JLabel("Guest Name"));
        p.add(new JLabel("Phone"));
        p.add(new JLabel("Room Type"));
        p.add(new JLabel("Room # (for direct)"));
        p.add(new JLabel("Max Price (type+cap)"));
        p.add(new JLabel(""));

        p.add(tfName);
        p.add(tfPhone);
        p.add(cbType);
        p.add(tfRoomNumber);
        p.add(tfMaxPrice);

        JButton btnBookByNum = new JButton("Book by Room #");
        btnBookByNum.addActionListener(e -> bookByRoomNumber());
        p.add(btnBookByNum);

        return p;
    }

    private JPanel buildActionsPanel() {
        JPanel p = new JPanel(new GridLayout(2, 4, 8, 8));
        p.setBorder(BorderFactory.createTitledBorder("Actions"));

        JButton btnShowAll = new JButton("Show All");
        JButton btnShowAvail = new JButton("Show Available");
        JButton btnShowBooked = new JButton("Show Booked");
        JButton btnCancel = new JButton("Cancel by Room #");

        JButton btnBookByType = new JButton("Book by Type");
        JButton btnBookByTypePrice = new JButton("Book by Type ≤ Price");
        JButton btnSearchGuest = new JButton("Search by Guest");
        JButton btnReset = new JButton("Reset/Refresh");

        btnShowAll.addActionListener(e -> {
            refreshTable(hotel.getAllRooms());
            log("Showing all rooms.");
        });
        btnShowAvail.addActionListener(e -> {
            refreshTable(hotel.getAvailableRooms());
            log("Showing available rooms.");
        });
        btnShowBooked.addActionListener(e -> {
            refreshTable(hotel.getBookedRooms());
            log("Showing booked rooms.");
        });
        btnCancel.addActionListener(e -> cancelByRoomNumber());

        btnBookByType.addActionListener(e -> bookByType());
        btnBookByTypePrice.addActionListener(e -> bookByTypeAndPrice());
        btnSearchGuest.addActionListener(e -> searchByGuest());
        btnReset.addActionListener(e -> {
            refreshTable(hotel.getAllRooms());
            clearInputs();
            log("Refreshed.");
        });

        p.add(btnShowAll);
        p.add(btnShowAvail);
        p.add(btnShowBooked);
        p.add(btnCancel);
        p.add(btnBookByType);
        p.add(btnBookByTypePrice);
        p.add(btnSearchGuest);
        p.add(btnReset);

        return p;
    }

    private void refreshTable(List<Room> list) {
        model.setRowCount(0);
        for (Room r : list) {
            model.addRow(new Object[]{
                    r.getRoomNumber(),
                    r.getRoomType(),
                    String.format("%.2f", r.getBasePrice()),
                    String.format("%.2f", r.getFinalPrice()),
                    r.isAvailable() ? "Yes" : "No",
                    r.getBookedBy() == null ? "-" : r.getBookedBy().toString()
            });
        }
    }

    private Guest buildGuestOrWarn() {
        String name = tfName.getText().trim();
        String phone = tfPhone.getText().trim();
        if (name.isBlank() || phone.isBlank()) {
            JOptionPane.showMessageDialog(this, "Enter guest name and phone.", "Missing data", JOptionPane.WARNING_MESSAGE);
            return null;
        }
        try {
            return new Guest(name, phone);
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Invalid data", JOptionPane.ERROR_MESSAGE);
            return null;
        }
    }

    private void bookByRoomNumber() {
        Guest g = buildGuestOrWarn();
        if (g == null) return;
        int num;
        try {
            num = Integer.parseInt(tfRoomNumber.getText().trim());
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Enter a valid room number.", "Invalid room #", JOptionPane.WARNING_MESSAGE);
            return;
        }
        String msg = hotel.bookRoom(num, g);
        log(msg);
        refreshTable(hotel.getAllRooms());
    }

    private void bookByType() {
        Guest g = buildGuestOrWarn();
        if (g == null) return;
        String type = cbType.getSelectedItem().toString();
        String msg = hotel.bookRoom(type, g);
        log(msg);
        refreshTable(hotel.getAllRooms());
    }

    private void bookByTypeAndPrice() {
        Guest g = buildGuestOrWarn();
        if (g == null) return;
        String type = cbType.getSelectedItem().toString();
        double max;
        try {
            max = Double.parseDouble(tfMaxPrice.getText().trim());
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Enter a valid maximum price.", "Invalid price", JOptionPane.WARNING_MESSAGE);
            return;
        }
        String msg = hotel.bookRoom(type, max, g);
        log(msg);
        refreshTable(hotel.getAllRooms());
    }

    private void cancelByRoomNumber() {
        int num;
        try {
            num = Integer.parseInt(tfRoomNumber.getText().trim());
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Enter a valid room number.", "Invalid room #", JOptionPane.WARNING_MESSAGE);
            return;
        }
        String msg = hotel.cancelBooking(num);
        log(msg);
        refreshTable(hotel.getAllRooms());
    }

    private void searchByGuest() {
        String name = JOptionPane.showInputDialog(this, "Enter guest name to search:");
        if (name == null || name.isBlank()) return;
        var results = hotel.findByGuestName(name.trim());
        if (results.isEmpty()) {
            log("❌ No booking found for " + name);
            JOptionPane.showMessageDialog(this, "No booking found for " + name);
        } else {
            refreshTable(results);
            log("✅ Found bookings for " + name);
        }
    }

    private void clearInputs() {
        tfRoomNumber.setText("");
        tfMaxPrice.setText("");
    }

    private void log(String s) {
        logArea.append(s + System.lineSeparator());
        logArea.setCaretPosition(logArea.getDocument().getLength());
    }

    public static void main(String[] args) {
        // Optional: use system look & feel for nicer UI
        try { UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName()); } catch (Exception ignored) {}
        SwingUtilities.invokeLater(() -> new HotelGUI().setVisible(true));
    }
}
