package BusRoute;

import java.util.LinkedList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        LinkedList<String> route = new LinkedList<>();

        // Initial seed stops (optional—you can also start empty or add to these)
        System.out.print("Enter number of initial bus stops to create the route: ");
        int initialCount = sc.nextInt();
        sc.nextLine(); // Clear newline buffer

        for (int i = 0; i < initialCount; i++) {
            System.out.print("Enter Stop " + (i + 1) + " name: ");
            route.addLast(sc.nextLine().trim());
        }

        int choice;
        do {
            System.out.println("\n========= BUS ROUTE MANAGEMENT SYSTEM =========");
            System.out.println("1. Add Bus Stop at the Beginning");
            System.out.println("2. Add Bus Stop at the End");
            System.out.println("3. Add Bus Stop at a Specified Position");
            System.out.println("4. Remove Bus Stop by Name");
            System.out.println("5. Remove Bus Stop by Position");
            System.out.println("6. Search for a Bus Stop");
            System.out.println("7. Display Complete Route");
            System.out.println("8. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // Clear newline buffer

            switch (choice) {
                case 1:
                    System.out.print("Enter bus stop name to add at beginning: ");
                    String firstStop = sc.nextLine().trim();
                    route.addFirst(firstStop);
                    System.out.println("Success: \"" + firstStop + "\" added at the beginning of the route.");
                    break;

                case 2:
                    System.out.print("Enter bus stop name to add at end: ");
                    String lastStop = sc.nextLine().trim();
                    route.addLast(lastStop);
                    System.out.println("Success: \"" + lastStop + "\" added at the end of the route.");
                    break;

                case 3:
                    System.out.print("Enter position (1 to " + (route.size() + 1) + "): ");
                    int addPos = sc.nextInt();
                    sc.nextLine();

                    if (addPos < 1 || addPos > route.size() + 1) {
                        System.out
                                .println("Error: Invalid position! Must be between 1 and " + (route.size() + 1) + ".");
                    } else {
                        System.out.print("Enter bus stop name: ");
                        String midStop = sc.nextLine().trim();
                        route.add(addPos - 1, midStop);
                        System.out.println("Success: \"" + midStop + "\" added at position " + addPos + ".");
                    }
                    break;

                case 4:
                    if (route.isEmpty()) {
                        System.out.println("Route is empty! No bus stops to remove.");
                        break;
                    }
                    System.out.print("Enter bus stop name to remove: ");
                    String removeName = sc.nextLine().trim();

                    // Case-insensitive match search
                    int foundIdx = -1;
                    for (int i = 0; i < route.size(); i++) {
                        if (route.get(i).equalsIgnoreCase(removeName)) {
                            foundIdx = i;
                            break;
                        }
                    }

                    if (foundIdx != -1) {
                        String removed = route.remove(foundIdx);
                        System.out.println("Success: \"" + removed + "\" removed from the route.");
                    } else {
                        System.out.println("Not Found: Bus stop \"" + removeName + "\" does not exist in the route.");
                    }
                    break;

                case 5:
                    if (route.isEmpty()) {
                        System.out.println("Route is empty! No bus stops to remove.");
                        break;
                    }
                    System.out.print("Enter position to remove (1 to " + route.size() + "): ");
                    int delPos = sc.nextInt();
                    sc.nextLine();

                    if (delPos < 1 || delPos > route.size()) {
                        System.out.println("Error: Invalid position! Must be between 1 and " + route.size() + ".");
                    } else {
                        String removedStop = route.remove(delPos - 1);
                        System.out.println("Success: \"" + removedStop + "\" at position " + delPos + " removed.");
                    }
                    break;

                case 6:
                    if (route.isEmpty()) {
                        System.out.println("Route is empty!");
                        break;
                    }
                    System.out.print("Enter bus stop name to search: ");
                    String searchName = sc.nextLine().trim();

                    int searchIdx = -1;
                    for (int i = 0; i < route.size(); i++) {
                        if (route.get(i).equalsIgnoreCase(searchName)) {
                            searchIdx = i;
                            break;
                        }
                    }

                    if (searchIdx != -1) {
                        System.out.println(
                                "Found: \"" + route.get(searchIdx) + "\" is at Stop #" + (searchIdx + 1) + ".");
                    } else {
                        System.out.println("Not Found: Bus stop \"" + searchName + "\" is not on this route.");
                    }
                    break;

                case 7:
                    if (route.isEmpty()) {
                        System.out.println("The bus route currently has no stops.");
                    } else {
                        System.out.println("\n--- Current Bus Route (" + route.size() + " Stops) ---");
                        for (int i = 0; i < route.size(); i++) {
                            System.out.print((i + 1) + ". " + route.get(i));
                            if (i < route.size() - 1) {
                                System.out.print("  -->  ");
                            }
                        }
                        System.out.println();
                    }
                    break;

                case 8:
                    System.out.println("Exiting Bus Route Management System...");
                    break;

                default:
                    System.out.println("Invalid choice! Please select between 1 and 8.");
            }
        } while (choice != 8);

        sc.close();
    }
}
