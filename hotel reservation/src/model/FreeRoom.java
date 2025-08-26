package model;

public class FreeRoom extends Room {
    //constructor
    public FreeRoom(String number, Double price, RoomType type) {
        super(number, 0.0, type);
    }
    //override to string
    @Override
    public String toString() {
        return "FreeRoom: " + "\troom-Number:- " + getRoomNumber() + "\tprice:- " + getRoomPrice() +
                "\troom-Type:- " + getRoomType();
    }
}
