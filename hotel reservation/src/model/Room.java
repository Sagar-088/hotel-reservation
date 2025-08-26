package model;

import java.util.Objects;


public class Room implements IRoom {
    //private instances
    private final String number;
    private final Double price;
    private final RoomType type;
    //constructor
    public Room(String number, Double price, RoomType type) {
        this.number = number;
        this.price = price;
        this.type = type;
    }
    //to get room typ
    @Override
    public RoomType getRoomType() {
        return type;
    }
    //to check if room is free
    @Override
    public boolean isFree() {
        return price != null && price == 0.0d;
    }
    //to get room id
    @Override
    public String getRoomId() {
        return number;
    }
    //get room number
    @Override
    public String getRoomNumber() {
        return number;
    }
    //get room price
    @Override
    public Double getRoomPrice() {
        return price;
    }
    //comparing two rooms
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Room other = (Room) obj;
        return Objects.equals(number, other.number);
    }
    //show room details
    @Override
    public String toString() {
        String label = isFree() ? "Free" : "Price " + price;
        return "room number:- " + number + " price:- " + label + " room type:- " + type;
    }
}
