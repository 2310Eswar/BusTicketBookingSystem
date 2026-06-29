package com.busbookingsystem;

import java.util.List;

public class Bus {
    private int busId;
    private String busType;
    private String seatType;
    private int totalSeats;
    private boolean[] seats;

    public int getBusId() {
        return busId;
    }

    public String getBusType() {
        return busType;
    }

    public String getSeatType() {
        return seatType;
    }

    public int getTotalSeats() {
        return totalSeats;
    }

    public boolean[] getSeats() {
        return seats;
    }

    @Override
    public String toString() {
        return "Bus{" +
                "busId=" + busId +
                ", busType='" + busType + '\'' +
                ", seatType='" + seatType + '\'' +
                ", totalSeats=" + totalSeats +
                ", seats=" + seats +
                '}';
    }
    public int getAvailableSeats() {
        int count = 0;
        for (Boolean seat : seats) {
            if (seat == false) {
                count++;
            }
        }
        return count;
    }
    public boolean bookSeat(int seatNumber) {
        if (0 >= seatNumber || seatNumber > totalSeats) {
            return false;
        }
        if (false == seats[seatNumber]) {
            seats[seatNumber] = true;
            return true;
        } else {
            return false;
        }
    }
    public boolean cancelSeat(int seatNumber){
        if (0 >= seatNumber || seatNumber > totalSeats) {
            return false;
        }
        if(seats[seatNumber]==true){
            seats[seatNumber]=false;
            return true;
        }
        else if(seats[seatNumber]==false){
            return false;
        }
        return true;
    }
    public void showAvailableSeats(){
        System.out.println("Available Seats are "+busId+":");
        for(int i=0;i<totalSeats;i++){
            if(seats[i]==false){
                System.out.print(i+1+" ");
            }
        }
    }

    public Bus(int busId, String busType, String seatType, int totalSeats) {
        this.busId = busId;
        this.busType = busType;
        this.seatType = seatType;
        this.totalSeats = totalSeats;
        this.seats = new boolean[totalSeats];
    }
}
