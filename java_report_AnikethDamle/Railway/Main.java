package Railway;

import java.util.InputMismatchException;
import java.util.Scanner;

// Custom checked exception for already booked seats
class SeatAlreadyBookedException extends Exception {
    public SeatAlreadyBookedException(String message) {
        super(message);
    }
}

// Reservation class managing seat bookings
class Reservation {
    private boolean[] seats; // false = available, true = booked
    private int totalSeats;

    public Reservation(int totalSeats) {
        this.totalSeats = totalSeats;
        this.seats = new boolean[totalSeats];
    }

    // Method to display current seat availability
    public void displaySeats() {
        System.out.print("Seat Status: ");
        for (int i = 0; i < totalSeats; i++) {
            System.out.print("[" + (i + 1) + ":" + (seats[i] ? "Booked" : "Free") + "] ");
        }
        System.out.println();
    }

    // Method to reserve a seat
    public void bookSeat(int seatNumber) throws SeatAlreadyBookedException {
        // 1. Check for invalid seat number (throws built-in exception)
        if (seatNumber < 1 || seatNumber > totalSeats) {
            throw new IllegalArgumentException(
                    "Invalid seat number! Please enter a seat between 1 and " + totalSeats + ".");
        }

        // 2. Check if seat is already booked (throws custom exception)
        if (seats[seatNumber - 1]) {
            throw new SeatAlreadyBookedException(
                    "Seat " + seatNumber + " is already booked! Please choose another seat.");
        }

        // 3. Reserve the seat
        seats[seatNumber - 1] = true;
        System.out.println("Success! Seat " + seatNumber + " has been reserved.");
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Reservation train = new Reservation(5); // Coach with 5 seats

        System.out.println("=== Railway Reservation Management System ===");

        while (true) {
            System.out.println();
            train.displaySeats();
            System.out.print("Enter seat number to book (1-5) or 0 to exit: ");

            try {
                int seatChoice = sc.nextInt();

                if (seatChoice == 0) {
                    System.out.println("Exiting reservation system...");
                    break;
                }

                train.bookSeat(seatChoice);

            } catch (InputMismatchException e) {
                // Handles non-numeric user input (e.g., entering "abc")
                System.out.println("Input Error: Please enter a valid integer number.");
                sc.nextLine(); // Clear invalid token from Scanner buffer

            } catch (IllegalArgumentException e) {
                // Handles out-of-range seat numbers (e.g., -2 or 10)
                System.out.println("Booking Error: " + e.getMessage());

            } catch (SeatAlreadyBookedException e) {
                // Handles custom exception when seat is already taken
                System.out.println("Reservation Failed: " + e.getMessage());

            } finally {
                // Always executes after every booking attempt
                System.out.println("Status: Transaction attempt completed.");
            }
        }

        sc.close();
    }
}
