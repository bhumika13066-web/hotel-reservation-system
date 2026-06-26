import java.util.*;
import java.io.*;

class Room {
    int roomNo;
    String category;
    boolean available;

    Room(int roomNo, String category) {
        this.roomNo = roomNo;
        this.category = category;
        this.available = true;
    }
}

class Booking {
    int bookingId;
    String customerName;
    Room room;

    Booking(int bookingId, String customerName, Room room) {
        this.bookingId = bookingId;
        this.customerName = customerName;
        this.room = room;
    }
}

public class HotelReservationSystem {

    static ArrayList<Room> rooms = new ArrayList<>();
    static ArrayList<Booking> bookings = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        rooms.add(new Room(101, "Standard"));
        rooms.add(new Room(102, "Standard"));
        rooms.add(new Room(201, "Deluxe"));
        rooms.add(new Room(301, "Suite"));

        int choice;

        do {
            System.out.println("\n===== HOTEL RESERVATION SYSTEM =====");
            System.out.println("1. Search Rooms");
            System.out.println("2. Book Room");
            System.out.println("3. Cancel Booking");
            System.out.println("4. View Bookings");
            System.out.println("5. Exit");

            System.out.print("Enter Choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    searchRooms();
                    break;

                case 2:
                    bookRoom();
                    break;

                case 3:
                    cancelBooking();
                    break;

                case 4:
                    viewBookings();
                    break;

                case 5:
                    saveBookings();
                    System.out.println("Thank You!");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 5);
    }

    static void searchRooms() {

        System.out.print("Enter Category (Standard/Deluxe/Suite): ");
        String category = sc.next();

        boolean found = false;

        System.out.println("\nAvailable Rooms:");

        for (Room r : rooms) {
            if (r.category.equalsIgnoreCase(category) && r.available) {
                System.out.println("Room No: " + r.roomNo);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No Rooms Available.");
        }
    }

    static void bookRoom() {

        sc.nextLine();

        System.out.print("Customer Name: ");
        String name = sc.nextLine();

        System.out.print("Room Category: ");
        String category = sc.nextLine();

        for (Room r : rooms) {

            if (r.category.equalsIgnoreCase(category) && r.available) {

                System.out.println("\n----- PAYMENT -----");
                System.out.println("Select Payment Method");
                System.out.println("1. UPI");
                System.out.println("2. Credit Card");
                System.out.println("3. Cash");

                System.out.print("Enter Choice: ");
                int paymentChoice = sc.nextInt();

                String paymentMethod;

                switch (paymentChoice) {
                    case 1:
                        paymentMethod = "UPI";
                        break;

                    case 2:
                        paymentMethod = "Credit Card";
                        break;

                    case 3:
                        paymentMethod = "Cash";
                        break;

                    default:
                        System.out.println("Invalid Payment Method");
                        return;
                }

                System.out.println("Processing Payment via "
                        + paymentMethod + "...");

                System.out.println("Payment Successful!");

                r.available = false;

                int id = bookings.size() + 1;

                Booking b = new Booking(id, name, r);
                bookings.add(b);

                saveBookings();

                System.out.println("\nBooking Confirmed!");
                System.out.println("Booking ID: " + id);
                System.out.println("Room Number: " + r.roomNo);

                return;
            }
        }

        System.out.println("Room Not Available!");
    }

    static void cancelBooking() {

        System.out.print("Enter Booking ID: ");
        int id = sc.nextInt();

        for (int i = 0; i < bookings.size(); i++) {

            if (bookings.get(i).bookingId == id) {

                bookings.get(i).room.available = true;

                bookings.remove(i);

                saveBookings();

                System.out.println("Booking Cancelled Successfully!");
                return;
            }
        }

        System.out.println("Booking Not Found!");
    }

    static void viewBookings() {

        if (bookings.isEmpty()) {
            System.out.println("No Bookings Found.");
            return;
        }

        System.out.println("\n===== BOOKING DETAILS =====");

        for (Booking b : bookings) {

            System.out.println("\nBooking ID: " + b.bookingId);
            System.out.println("Customer: " + b.customerName);
            System.out.println("Room No: " + b.room.roomNo);
            System.out.println("Category: " + b.room.category);
        }
    }

    static void saveBookings() {

        try {

            FileWriter fw = new FileWriter("bookings.txt");

            for (Booking b : bookings) {

                fw.write(
                    b.bookingId + "," +
                    b.customerName + "," +
                    b.room.roomNo + "," +
                    b.room.category + "\n"
                );
            }

            fw.close();

        } catch (Exception e) {
            System.out.println("File Error");
        }
    }
}