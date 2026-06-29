package com.booking;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        BusTicketBookingSystem system = new BusTicketBookingSystem();
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("\nBus Ticket Booking System");
            System.out.println("1. Sign Up");
            System.out.println("2. Login");
            System.out.println("3. Show Available Buses");
            System.out.println("4. Book Ticket");
            System.out.println("5. View Tickets");
            System.out.println("6. Cancel Ticket");
            System.out.println("7. Show Bus Summary");
            System.out.println("8. Exit");
            System.out.println("Enter your choice:");
            int choice = sc.nextInt();
            sc.nextLine();
            switch (choice) {
                case 1: system.signUp(sc); break;
                case 2: system.login(sc); break;
                case 3: system.showAvailableBuses(); break;
                case 4: system.bookTicket(sc); break;
                case 5: system.viewTickets(); break;
                case 6: system.cancelTicket(sc); break;
                case 7: system.showBusSummary(); break;
                case 8:
                    System.out.println("Thank you!!!");
                    return;
                default:
                    System.out.println("Enter a Valid choice");
            }
        }
    }
}
