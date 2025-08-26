package ui;

import api.HotelResource;
import model.IRoom;
import model.Reservation;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;

public class MainMenu {
    //hotel resource reference.
    private static final HotelResource hotelRes = HotelResource.getInstance();
    //for user input.
    private static final Scanner sc = new Scanner(System.in);
    //date format
    private static final SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd");

    //display main menu.
    public static void show() {
        int exit = 0;
        while (exit == 0) {
            try {
                System.out.println("-----MAIN_MENU------");
                System.out.println("1. Find and reserve a room");
                System.out.println("2. See my reservations");
                System.out.println("3. Create an account");
                System.out.println("4. Admin");
                System.out.println("5. Exit");
                System.out.println("please select a number between 1 to 5 ");

                int opt = Integer.parseInt(sc.nextLine());

                switch (opt) {
                    //find and reserve room
                    case 1:
                        findAndReserve();
                        System.out.println("Please find and reserve your room here ");
                        break;
                    case 2:
                        //find reservations.
                        seeReservations();
                        System.out.println("Please find your reservation here");
                        break;
                    case 3:
                        //create account
                        createAccount();
                        System.out.println("please create your account here");
                        break;
                    case 4:
                        //display main menu
                        AdminMenu.show(sc);
                        System.out.println("Displaying Admin Menu");
                        break;
                    case 5:
                        //closing application
                        System.out.println("exiting from application");
                        exit = 1;
                        break;
                    default:
                        System.out.println("error please do enter valid number");
                        break;
                }
            } catch (NumberFormatException ex) {
                System.out.println("The provided input is invalid enter a number");
            }
        }
    }
    //add 7 days to date.
    private static Date addWeek(Date d) {
        Calendar cal = Calendar.getInstance();
        cal.setTime(d);
        cal.add(Calendar.DAY_OF_MONTH, 7);
        return cal.getTime();
    }
    //find and reserve a room
    private static void findAndReserve() {
        try {
            System.out.println("enter check in date in yyyy-MM-dd format: ");
            Date in = format.parse(sc.nextLine());

            System.out.println("enter check out date in yyyy-MM-dd format: ");
            Date out = format.parse(sc.nextLine());

            Collection<IRoom> found = hotelRes.findRoom(in, out);

            if (found.isEmpty()) {
                System.out.println("no rooms are available for the dates (");

                Date newIn = addWeek(in);
                Date newOut = addWeek(out);
                Collection<IRoom> alt = hotelRes.findRoom(newIn, newOut);

                if (alt.isEmpty()) {
                    System.out.println("no alternative rooms founds");
                } else {
                    System.out.println("new check In Date: " + format.format(newIn));
                    System.out.println("new check Out Date: " + format.format(newOut));
                    bookRoom(alt, newIn, newOut);
                }
            } else {
                System.out.println("rooms are available in yours selected dates");
                bookRoom(found, in, out);
            }
        } catch (ParseException ex) {
            System.out.println("invalid date format try this yyyy-MM-dd");
        }
    }
//create new account
    private static void createAccount() {
        try {
            System.out.println("Enter your email in correct format ");
            String mail = sc.nextLine();

            System.out.println("Enter first name ");
            String fname = sc.nextLine();

            System.out.println("Enter last name ");
            String lname = sc.nextLine();

            hotelRes.createCustomer(mail, fname, lname);
            System.out.println("Account Created Successfully");
        } catch (IllegalArgumentException ex) {
            System.out.println("Error creating an account: " + ex.getMessage());
        }
    }
//see reservations
    private static void seeReservations() {
        System.out.println("Enter your email ");
        String mail = sc.nextLine();
        Collection<Reservation> res = hotelRes.getReservations(mail);

        System.out.println(res == null || res.isEmpty() ?
                "reservation are not found for the email" : "Your reservations are here : ");

        if (res != null && !res.isEmpty()) {
            res.forEach(System.out::println);
        }
    }
//to book room.
    private static void bookRoom(Collection<IRoom> rms, Date in, Date out) {
        if (rms.isEmpty()) {
            System.out.println("no available rooms to book:-");
            return;
        }

        System.out.println("here some available rooms for you:-");
        rms.forEach(System.out::println);

        boolean active = true;
        while (active) {
            System.out.println("Do you want to book a room? (y/n):-");
            String ans = sc.nextLine();

            if ("y".equalsIgnoreCase(ans)) {
                System.out.println("Do you have an account? (y/n):- ");
                String acc = sc.nextLine();

                if ("y".equalsIgnoreCase(acc)) {
                    System.out.println("Enter your email here :");
                    String mail = sc.nextLine();

                    if (hotelRes.getCustomer(mail) == null) {
                        System.out.println("Your Account not found,\nPlease create it first");
                        return;
                    }

                    System.out.println("Please enter room number to reserve:");
                    String num = sc.nextLine();
                    IRoom r = hotelRes.getRoom(num);

                    if (rms.contains(r)) {
                        hotelRes.bookRoom(mail, r, in, out);
                        System.out.println("reservation successfully done! ");
                    } else {
                        System.out.println("error NO rooms available for these days ");
                    }
                } else if ("n".equalsIgnoreCase(acc)) {
                    createAccount();
                } else {
                    System.out.println("invalid input please enter y or n!");
                }
                active = false;
            } else if ("n".equalsIgnoreCase(ans)) {
                active = false;
            } else {
                System.out.println("invalid input please enter y or n!");
            }
        }
    }
}
