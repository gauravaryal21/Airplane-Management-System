import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class FlightBookingSystem {
    private static final Scanner SC = new Scanner(System.in);
    private static final FlightRepository flightRepo = new FlightRepository();
    private static final BookingService bookingService = new BookingService();
    private static final DateTimeFormatter DT = DateTimeFormatter.ofPattern("dd-MMM-yyyy HH:mm");

    public static void main(String[] args) {
        flightRepo.seed();
        println("\n===== Flight Booking System =====\n");
        while (true) {
            try {
                println("1) List Flights\n2) View Flight & Seats\n3) Create Booking\n4) Pay for Booking\n5) View My Bookings\n6) Cancel Booking\n0) Exit");
                print("Choose: ");
                String ch = SC.nextLine().trim();
                switch (ch) {
                    case "1": listFlights(); break;
                    case "2": viewFlight(); break;
                    case "3": createBooking(); break;
                    case "4": payForBooking(); break;
                    case "5": viewBookings(); break;
                    case "6": cancelBooking(); break;
                    case "0": println("Thank you, Please visit again!"); return;
                    default: println("Invalid choice.\n");
                }
            } catch (Exception ex) {
                println("Error: " + ex.getMessage());
            }
        }
    }
private static void listFlights() {
        println("\n-- Flights --");
        for (Flight f : flightRepo.findAll()) {
            println(f.summary());
        }
        println("");
    }

    private static void viewFlight() {
        print("Enter Flight ID: ");
        String id = SC.nextLine().trim();
        Flight f = flightRepo.findById(id);
        if (f == null) { println("Not found.\n"); return; }
        println("\n" + f.detailed());
        println("Seat Map (X = reserved):");
        f.printSeatMap();
        println("");
    }
 private static void createBooking() {
        print("Passenger Name: ");
        String name = SC.nextLine().trim();
        print("Passenger Email: ");
        String email = SC.nextLine().trim();
        Passenger p = new Passenger(name, email);

        print("Flight ID: ");
        String id = SC.nextLine().trim();
        Flight f = flightRepo.findById(id);
        if (f == null) { println("Flight not found.\n"); return; }

        println("Seat Map (X = reserved):");
        f.printSeatMap();
        print("Choose Seat (e.g., 1A): ");
        String seatNo = SC.nextLine().trim().toUpperCase();

        Booking b = bookingService.createBooking(f, seatNo, p);
        if (b == null) { println("Could not create booking.\n"); return; }
        println("\nBooking CREATED (pending payment)\n" + b.brief());
        println("");
    }
    private static void payForBooking() {
        print("Enter Booking ID: ");
        String id = SC.nextLine().trim();
        Booking b = bookingService.findById(id);
        if (b == null) { println("Booking not found.\n"); return; }

        println("\n-- Payment Methods --\n1) Card\n2) UPI\n3) Wallet");
        print("Choose method: ");
        String m = SC.nextLine().trim();
        switch (m) {
            case "1": println("Payment method: Card"); break;
            case "2": println("Payment method: UPI"); break;
            case "3": println("Payment method: Wallet"); break;
            default: println("Invalid."); return;
        }
