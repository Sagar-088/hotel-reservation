package api;

import Service.CustomerService;
import Service.ReservationService;
import model.Customer;
import model.IRoom;
import model.Reservation;
import java.util.Collection;
import java.util.Date;
import java.util.Objects;

//hotel
public class HotelResource {
    //singleton
    private static HotelResource hotelRes;
    //services
    private final CustomerService custServ;
    private final ReservationService resServ;

    //constructor
    private HotelResource() {
        this.custServ = CustomerService.getInstance();
        this.resServ = ReservationService.getInstance();
    }
    //singleton method
    public static HotelResource getInstance() {
        if (hotelRes == null) {
            hotelRes = new HotelResource();
        }
        return hotelRes;
    }
    //getter method for customer
    public Customer getCustomer(String mail) {
        return custServ.getCustomer(mail);
    }
    //this to create account
    public void createCustomer(String mail, String fname, String lname) {
        custServ.addCustomer(mail, fname, lname);
    }
    //getter method for IRoom
    public IRoom getRoom(String num) {
        return resServ.getRoom(num);
    }
    //this is for booking a room
    public Reservation bookRoom(String mail, IRoom r, Date in, Date out) {
        Customer c = custServ.getCustomer(mail);
        if (Objects.isNull(c)) {
            System.out.println("sorry there is no customer with email= " + mail);
            return null;
        }
        return resServ.reserveRoom(c, r, in, out);
    }
    //To get reservation
    public Collection<Reservation> getReservations(String mail) {
        Customer c = custServ.getCustomer(mail);
        if (Objects.isNull(c)) {
            System.out.println("sorry there is no customer here= " + mail);
            return null;
        }
        return resServ.getCustomerRes(c);
    }
    //to find room
    public Collection<IRoom> findRoom(Date in, Date out) {
        return resServ.findRooms(in, out);
    }
}
