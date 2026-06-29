package com.busticketbooking;

// Bus class represents a single bus in the system.
// The most important part is the seats[] array.
// seats[0] = seat 1, seats[1] = seat 2, ... (0-based index)
// false = seat is AVAILABLE
// true  = seat is BOOKED

public class Bus {

    // --- FIELDS ---
    private int busId;            // unique bus number (1, 2, 3, 4)
    private String busType;       // "AC" or "Non-AC"
    private String seatType;      // "Seater" or "Sleeper"
    private int totalSeats;       // total number of seats in this bus
    private boolean[] seats;      // array to track booked/available seats

    // --- CONSTRUCTOR ---
    public Bus(int busId, String busType, String seatType, int totalSeats) {
        this.busId = busId;
        this.busType = busType;
        this.seatType = seatType;
        this.totalSeats = totalSeats;
        // Java sets all boolean values to false by default = all seats AVAILABLE
        this.seats = new boolean[totalSeats];
    }

    // --- METHOD: Count how many seats are still available ---
    public int getAvailableSeats() {
        int count = 0;
        for (int i = 0; i < totalSeats; i++) {
            if (seats[i] == false) {
                count++;
            }
        }
        return count;
    }

    // --- METHOD: Print all available seat numbers (1-based for display) ---
    public void showAvailableSeats() {
        System.out.println("Available seats in Bus " + busId + ":");
        for (int i = 0; i < totalSeats; i++) {
            if (seats[i] == false) {
                System.out.print((i + 1) + " ");
            }
        }
        System.out.println();
    }

    // --- METHOD: Book a specific seat (seatNumber is 0-based) ---
    public boolean bookSeat(int seatNumber) {
        if (seatNumber < 0 || seatNumber >= totalSeats) {
            System.out.println("Seat number out of range!");
            return false;
        }
        if (seats[seatNumber] == true) {
            System.out.println("Seat " + (seatNumber + 1) + " is already booked!");
            return false;
        }
        seats[seatNumber] = true;
        return true;
    }

    // --- METHOD: Cancel a specific seat (seatNumber is 0-based) ---
    public boolean cancelSeat(int seatNumber) {
        if (seatNumber < 0 || seatNumber >= totalSeats) {
            return false;
        }
        if (seats[seatNumber] == false) {
            System.out.println("Seat " + (seatNumber + 1) + " was not booked!");
            return false;
        }
        seats[seatNumber] = false;
        return true;
    }

    // --- GETTER METHODS ---
    public int getBusId()       { return busId; }
    public String getBusType()  { return busType; }
    public String getSeatType() { return seatType; }
    public int getTotalSeats()  { return totalSeats; }

    @Override
    public String toString() {
        return "Bus ID : " + busId
                + " | Type : " + busType
                + " | Seat Type : " + seatType
                + " | Total : " + totalSeats
                + " | Available : " + getAvailableSeats();
    }
}
