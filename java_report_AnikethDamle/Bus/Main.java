package Bus;

import java.util.Scanner;

class BusReservation {
    private boolean[] seats;

    public BusReservation(int totalSeats) {
        seats = new boolean[totalSeats]; // false = available, true = booked
    }

    // 1. UNSYNCHRONIZED METHOD: Prone to Race Condition
    public void bookSeatUnsync(String customerName, int seatNumber) {
        System.out.println(customerName + " is checking availability for Seat " + seatNumber + "...");

        if (!seats[seatNumber - 1]) {
            // Simulate network/processing delay so both threads overlap here
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

            seats[seatNumber - 1] = true;
            System.out.println("SUCCESS (Unsync): Seat " + seatNumber + " booked for " + customerName + "!");
        } else {
            System.out.println(
                    "FAILED (Unsync): Seat " + seatNumber + " is already booked. Sorry, " + customerName + ".");
        }
    }

    // 2. SYNCHRONIZED METHOD: Thread-Safe (Prevents Race Condition)
    public synchronized void bookSeatSync(String customerName, int seatNumber) {
        System.out.println(customerName + " is checking availability for Seat " + seatNumber + "...");

        if (!seats[seatNumber - 1]) {
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

            seats[seatNumber - 1] = true;
            System.out.println("SUCCESS (Sync): Seat " + seatNumber + " booked for " + customerName + "!");
        } else {
            System.out
                    .println("FAILED (Sync): Seat " + seatNumber + " is already booked. Sorry, " + customerName + ".");
        }
    }
}

// Thread representing a customer booking a seat
class CustomerThread extends Thread {
    private BusReservation bus;
    private String customerName;
    private int seatNumber;
    private boolean useSync;

    public CustomerThread(BusReservation bus, String customerName, int seatNumber, boolean useSync) {
        this.bus = bus;
        this.customerName = customerName;
        this.seatNumber = seatNumber;
        this.useSync = useSync;
    }

    @Override
    public void run() {
        if (useSync) {
            bus.bookSeatSync(customerName, seatNumber);
        } else {
            bus.bookSeatUnsync(customerName, seatNumber);
        }
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Customer 1 Name: ");
        String customer1 = sc.nextLine();

        System.out.print("Enter Customer 2 Name: ");
        String customer2 = sc.nextLine();

        System.out.print("Enter Seat Number to book (1-10): ");
        int seatNum = sc.nextInt();

        if (seatNum < 1 || seatNum > 10) {
            System.out.println("Invalid seat number! Please enter between 1 and 10.");
            sc.close();
            return;
        }

        // --- PART 1: WITHOUT SYNCHRONIZATION (Race Condition) ---
        System.out.println("\n=== 1. WITHOUT SYNCHRONIZATION (Race Condition Occurs) ===");
        BusReservation unsyncBus = new BusReservation(10);
        CustomerThread t1 = new CustomerThread(unsyncBus, customer1, seatNum, false);
        CustomerThread t2 = new CustomerThread(unsyncBus, customer2, seatNum, false);

        t1.start();
        t2.start();

        // Wait for both threads to finish before starting Part 2
        try {
            t1.join();
            t2.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // --- PART 2: WITH SYNCHRONIZATION (Safe Access) ---
        System.out.println("\n=== 2. WITH SYNCHRONIZATION (Safe Access) ===");
        BusReservation syncBus = new BusReservation(10);
        CustomerThread t3 = new CustomerThread(syncBus, customer1, seatNum, true);
        CustomerThread t4 = new CustomerThread(syncBus, customer2, seatNum, true);

        t3.start();
        t4.start();

        try {
            t3.join();
            t4.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        sc.close();
    }
}
