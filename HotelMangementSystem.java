
import java.util.*;

class RoomNotFoundException extends Exception {
    RoomNotFoundException(String msg) {
        super(msg);
    }
}

class DuplicateRoomException extends Exception {
    DuplicateRoomException(String msg) {
        super(msg);
    }
}

class InvalidPriceException extends Exception {
    InvalidPriceException(String msg) {
        super(msg);
    }
}

class Hotel {
    int roomId;
    String guestName, roomType;
    double price;

    Hotel(int id, String name, String type, double price) {
        roomId = id;
        guestName = name;
        roomType = type;
        this.price = price;
    }

    void display() {
        System.out.println("Room ID: " + roomId);
        System.out.println("Guest Name: " + guestName);
        System.out.println("Room Type: " + roomType);
        System.out.println("Price: " + price);
        System.out.println("-------------------");
    }
}

public class HotelMangementSystem {

    static HashMap<Integer, Hotel> rooms = new HashMap<>();
    static Scanner sc = new Scanner(System.in);

    // Add Booking
    static void addBooking() throws Exception {
        System.out.print("Enter Room ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        if (id <= 0)
            throw new RoomNotFoundException("Invalid Room ID!");

        if (rooms.containsKey(id))
            throw new DuplicateRoomException("Duplicate Room ID!");

        System.out.print("Enter Guest Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Room Type: ");
        String type = sc.nextLine();

        System.out.print("Enter Price: ");
        double price = sc.nextDouble();

        if (!Double.isFinite(price) || price <= 0)
            throw new InvalidPriceException("Invalid Price!");

        rooms.put(id, new Hotel(id, name, type, price));
        System.out.println("Booking Added Successfully!");
    }

    // Display All
    static void display() {
        if (rooms.isEmpty()) {
            System.out.println("No bookings available!");
            return;
        }

        for (Hotel h : rooms.values())
            h.display();
    }

    // Search Booking
    static void search() throws RoomNotFoundException {
        System.out.print("Enter Room ID: ");
        int id = sc.nextInt();

        if (!rooms.containsKey(id))
            throw new RoomNotFoundException("Room Not Found!");

        rooms.get(id).display();
    }

    // Update Booking
    static void update() throws Exception {
        System.out.print("Enter Room ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        if (!rooms.containsKey(id))
            throw new RoomNotFoundException("Room Not Found!");

        Hotel h = rooms.get(id);

        System.out.print("Enter New Guest Name: ");
        String name = sc.nextLine();

        System.out.print("Enter New Room Type: ");
        String type = sc.nextLine();

        System.out.print("Enter New Price: ");
        double price = sc.nextDouble();

        if (!Double.isFinite(price) || price <= 0)
            throw new InvalidPriceException("Invalid Price!");

        h.guestName = name;
        h.roomType = type;
        h.price = price;

        System.out.println("Booking Updated Successfully!");
    }

    // Delete Booking
    static void delete() throws RoomNotFoundException {
        System.out.print("Enter Room ID: ");
        int id = sc.nextInt();

        if (!rooms.containsKey(id))
            throw new RoomNotFoundException("Room Not Found!");

        rooms.remove(id);
        System.out.println("Booking Deleted Successfully!");
    }

    // Search By Room Type
    static void searchByType() {
        sc.nextLine();

        System.out.print("Enter Room Type: ");
        String type = sc.nextLine();

        boolean found = false;

        for (Hotel h : rooms.values()) {
            if (h.roomType.equalsIgnoreCase(type)) {
                h.display();
                found = true;
            }
        }

        if (!found)
            System.out.println("No Room Found!");
    }

    public static void main(String[] args) {
        int choice = 0;

        do {
            try {
                System.out.println("\n--- HOTEL MANAGEMENT SYSTEM ---");
                System.out.println("1. Add Booking");
                System.out.println("2. Display All");
                System.out.println("3. Search Booking");
                System.out.println("4. Update Booking");
                System.out.println("5. Delete Booking");
                System.out.println("6. Search By Room Type");
                System.out.println("7. Exit");

                System.out.print("Enter Choice: ");
                choice = sc.nextInt();

                switch (choice) {
                    case 1: addBooking(); break;
                    case 2: display(); break;
                    case 3: search(); break;
                    case 4: update(); break;
                    case 5: delete(); break;
                    case 6: searchByType(); break;
                    case 7: System.out.println("Thank You!"); break;
                    default: System.out.println("Invalid Choice!");
                }

            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
                sc.nextLine();
            }

        } while (choice != 7);

        sc.close();
    }
}