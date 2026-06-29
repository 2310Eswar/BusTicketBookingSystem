package com.booking;

public class Bus {
    private int id;
    private String busType;
    private String seatType;
    private int totalSeats;
    private boolean[] seats;

    public Bus(int id, String busType, String seatType, int totalSeats) {
        this.id = id;
        this.busType = busType;
        this.seatType = seatType;
        this.totalSeats = totalSeats;
        this.seats = new boolean[totalSeats];
    }

    public int getId() {
        return id;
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

    public int getAvailableSeats() {
        int count = 0;
        for (boolean seat : seats) {
            if (seat == false) { count++; }
        }
        return count;
    }

    public boolean bookSeat(int seatNumber){
        if (seatNumber < 0 || seatNumber >= totalSeats) return false;
        if (seats[seatNumber] == true) {
            seats[seatNumber] = false;
            return true;
        }
        return false;
    }

    public boolean cancelSeat(int seatNumber){
        if (seatNumber < 0 || seatNumber >= totalSeats) return false;
        if (seats[seatNumber] == true) {
            seats[seatNumber] = false;
            return true;
        }
        return false;
    }

    public void showAvailableSeats(){
        System.out.println("Available seats for Bus " + id + " : " );
        for(int i=0;i<totalSeats;i++){
            if(!seats[i]){
                System.out.println((i+1) + " ");
            }
        }
        System.out.println();
    }

    @Override
    public String toString() {
        return "Bus{" +
                "id=" + id +
                ", busType='" + busType + '\'' +
                ", seatType='" + seatType + '\'' +
                ", totalSeats=" + totalSeats +
                ", seats=" + seats +
                '}';
    }
}
