package model;

import java.util.Date;

//reserve
public class Reservation {

    //customer info
    private final Customer cust;
    //room book
    private final IRoom room;
    //for check in and out
    private final Date inDate;
    private final Date outDate;

    //constructor
    public Reservation(Customer cust, IRoom room, Date inDate, Date outDate) {
        this.cust = cust;
        this.room = room;
        this.inDate = inDate;
        this.outDate = outDate;
    }
    //get methods
    public Customer getCustomer() {
        return cust;
    }

    public Date getCheckOutDate() {
        return outDate;
    }

    public IRoom getRoom() {
        return room;
    }

    public Date getCheckInDate() {
        return inDate;
    }
    //toString and to show reservation details.
    @Override
    public String toString() {
        return "reservation details -> \t" + "customer:- " + cust +
                "\tRoom:- " + room + "\tcheckInDate:- " + inDate + "\tcheckOutDate:- " + outDate;
    }
}
