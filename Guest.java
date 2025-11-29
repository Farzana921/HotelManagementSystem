package hotelmanagementsystem;

import java.util.Objects;

public class Guest {
    private final String name;
    private final String phoneNumber;

    public Guest(String name, String phoneNumber) {
        if (name == null || name.isBlank()) throw new IllegalArgumentException("Name required");
        if (phoneNumber == null || phoneNumber.isBlank()) throw new IllegalArgumentException("Phone required");
        this.name = name.trim();
        this.phoneNumber = phoneNumber.trim();
    }

    public String getName() { return name; }
    public String getPhoneNumber() { return phoneNumber; }

    @Override
    public String toString() { return name + " (" + phoneNumber + ")"; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Guest)) return false;
        Guest guest = (Guest) o;
        return name.equalsIgnoreCase(guest.name) && phoneNumber.equals(guest.phoneNumber);
    }

    @Override
    public int hashCode() { return Objects.hash(name.toLowerCase(), phoneNumber); }
}
