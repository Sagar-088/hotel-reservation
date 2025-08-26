package api;

import Service.CustomerService;
import Service.ReservationService;
import model.Customer;
import model.IRoom;
import java.util.Collection;
import java.util.List;

//admin
public class AdminResource {

    //Singleton instance
    private static AdminResource adminRes;
    //customer service
    private final CustomerService custServ;
    //Reservation service
    private final ReservationService resServ;


    //getter methods
    private AdminResource() {
        this.custServ = CustomerService.getInstance();
        this.resServ = ReservationService.getInstance();
    }

    public static AdminResource getInstance() {
        if (adminRes == null) {
            adminRes = new AdminResource();
        }
        return adminRes;
    }

    public Customer getCustomer(String mail) {
        return custServ.getCustomer(mail);
    }

    public void addRoom(List<IRoom> rms) {
        for (IRoom r : rms) {
            resServ.addRoom(r);
        }
    }

    public Collection<IRoom> getAllRooms() {
        return resServ.getAllRooms();
    }

    public Collection<Customer> getAllCustomers() {
        return custServ.getAllCustomers();
    }
    //to show
    public void displayAllRes() {
        resServ.printAllRes();
    }
}
