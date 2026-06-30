package com.busbookingsystem;

public class Bus {
    private int id;
    private String seatType;
    private String busType;
    private int totalSeats;
    private boolean seats;

    public int getId() {
        return id;
    }

    public String getSeatType() {
        return seatType;
    }

    public String getBusType() {
        return busType;
    }

    public int getTotalSeats() {
        return totalSeats;
    }

    public boolean isSeats() {
        return seats;
    }
    public int getAvailableSeats(){

    }
    public boolean bookSeat(int seatNumber){

    }
    public boolean cancelTicket(int seatNumber){

    }
    public void showAvailableSeats(){

    }

    @Override
    public String toString() {
        return "Bus{" +
                "id=" + id +
                ", seatType='" + seatType + '\'' +
                ", busType='" + busType + '\'' +
                ", totalSeats=" + totalSeats +
                ", seats=" + seats +
                '}';
    }
}
