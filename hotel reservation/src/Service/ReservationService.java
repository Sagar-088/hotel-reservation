package Service;

import model.Customer;
import model.IRoom;
import model.Reservation;
import java.util.*;

//reserve
public class ReservationService {
    //singleton and map of rooms
    private static ReservationService resvServ;
    private final Map<String, IRoom> rooms;
    //list of reservations
    private final List<Reservation> bookings;
    //private constructor
    private ReservationService() {
        this.rooms = new HashMap<>();
        this.bookings = new ArrayList<>();
    }
//singleton instance.
    public static ReservationService getInstance() {
        if (resvServ == null) {
            resvServ = new ReservationService();
        }
        return resvServ;
    }
    //to add a room.
    public void addRoom(IRoom r) {
        if (rooms.containsKey(r.getRoomId())) {
            System.out.println("Sorry this room is already available");
            return;
        }
        rooms.put(r.getRoomId(), r);
    }
        //to get room by id .
    public IRoom getRoom(String id) {
        return rooms.get(id);
    }
    //to reserve a room
    public Reservation reserveRoom(Customer c, IRoom r, Date in, Date out) {
        Reservation res = new Reservation(c, r, in, out);
        bookings.add(res);
        return res;
    }
    //to find available rooms.
    public Collection<IRoom> findRooms(Date in, Date out) {
        Collection<IRoom> available = new ArrayList<>(rooms.values());
        List<IRoom> notAvail = new ArrayList<>();
        for (Reservation rs : bookings) {
            if (rs.getCheckInDate().before(out) && in.before(rs.getCheckOutDate())) {
                notAvail.add(rs.getRoom());
            }
        }
        available.removeAll(notAvail);
        return available;
    }
// to get customer reservation.
    public Collection<Reservation> getCustomerRes(Customer c) {
        if (bookings == null) {
            return Collections.emptyList();
        }
        Collection<Reservation> result = new ArrayList<>();
        for (Reservation rs : bookings) {
            if (rs.getCustomer().equals(c)) {
                result.add(rs);
            }
        }
        return result;
    }
    //this will print all reservation.
    public void printAllRes() {
        for (Reservation rs : bookings) {
            System.out.println(rs + "\t");
        }
        if (bookings.isEmpty()) {
            System.out.println("no reservation is currently showing:-");
        }
    }

    public Collection<IRoom> getAllRooms() {
        return rooms.values();
    }
}
