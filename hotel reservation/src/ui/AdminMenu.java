package ui;

import api.AdminResource;
import model.Customer;
import model.IRoom;
import model.Room;
import model.RoomType;
import java.util.Collection;
import java.util.Collections;
import java.util.Scanner;


public class AdminMenu {
    //admin resource reference.
    private static final AdminResource adminRes = AdminResource.getInstance();
    //this displays admin menu
    public static void show(Scanner sc) {
        int exit = 0;
        while (exit == 0) {
            try {
                System.out.println("-----Admin Menu-----");
                System.out.println("1. see all customers");
                System.out.println("2. see all rooms");
                System.out.println("3. see all reservations");
                System.out.println("4. add a room");
                System.out.println("5. back to main menu");

                try {
                    int choice = Integer.parseInt(sc.nextLine());
                    switch (choice) {
                        //show all customers
                        case 1:
                            Collection<Customer> customers = adminRes.getAllCustomers();
                            if (customers.isEmpty()) {
                                System.out.println("no customers found");
                            } else {
                                customers.forEach(System.out::println);
                            }
                            break;
                        //show all rooms.
                        case 2:
                            Collection<IRoom> rooms = adminRes.getAllRooms();
                            if (rooms.isEmpty()) {
                                System.out.println("no rooms found ");
                            } else {
                                rooms.forEach(System.out::println);
                            }
                            break;
                        //show reservations.
                        case 3:
                            adminRes.displayAllRes();
                            System.out.println("All reservations");
                            break;
                        //show rooms.
                        case 4:
                            addRoom(sc);
                            System.out.println("Showing all rooms");
                            break;
                        //back to  main menu.
                        case 5:
                            System.out.println("Back to MAIN MENU");
                            exit = 1;
                            break;

                        default:
                            System.out.println("Enter a number between 1 - 5 Thank you!");
                            break;
                    }
                } catch (NumberFormatException ex) {
                    System.out.println("Error enter a number between 1 - 5.");
                }
            } catch (Exception ignore) {}
        }
    }
//add new rooms.
    private static void addRoom(Scanner sc) {
        int loop = 0;
        while (loop == 0) {
            System.out.println("enter the room number ");
            String num = sc.nextLine();

            double price = getValidPrice(sc);

            System.out.println("enter room type for single press 1 and double press 2");
            int t = Integer.parseInt(sc.nextLine());

            RoomType type;
            if (t == 1) {
                type = RoomType.SINGLE;
            } else if (t == 2) {
                type = RoomType.DOUBLE;
            } else {
                System.out.println("Error please give valid input");
                continue;
            }

            IRoom r = new Room(num, price, type);
            adminRes.addRoom(Collections.singletonList(r));
            System.out.println("room added successfully!");

            System.out.println("do you want to add another room? (y/n) ");
            String in = sc.nextLine();
            if (!"y".equalsIgnoreCase(in)) {
                loop = 1;
            }
        }
    }
//to validate price.
    private static double getValidPrice(Scanner sc) {
        while (true) {
            try {
                System.out.println("enter room price: ");
                return Double.parseDouble(sc.nextLine());
            } catch (NumberFormatException ex) {
                System.out.println("invalid input enter a valid number for the price.");
            }
        }
    }
}
