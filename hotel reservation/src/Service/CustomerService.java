package Service;

import model.Customer;
import java.util.*;

public class CustomerService {
    //singleton instance
    private static CustomerService customerSer;
    //map of customer custServ,
    private final Map<String, Customer> custServ;
    //private constructor
    private CustomerService() {
        this.custServ = new HashMap<>();
    }
//singleton instance
    public static CustomerService getInstance() {
        if (customerSer == null) {
            customerSer = new CustomerService();
        }
        return customerSer;
    }
// to add new customer
    public void addCustomer(String mail, String fname, String lname) {
        if (custServ.containsKey(mail)) {
            throw new IllegalArgumentException(" Error email  already registered");
        }
        Customer c = new Customer(fname, lname, mail);
        custServ.put(mail, c);
    }
    //get customer mail
    public Customer getCustomer(String mail) {
        return custServ.get(mail);
    }
    //get all customers method
    public Collection<Customer> getAllCustomers() {
        return custServ.values();
    }
}
