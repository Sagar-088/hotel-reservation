package model;


public interface IRoom {
    String getRoomId();
    String getRoomNumber();
    Double getRoomPrice();
    RoomType getRoomType();
    boolean isFree();
}
