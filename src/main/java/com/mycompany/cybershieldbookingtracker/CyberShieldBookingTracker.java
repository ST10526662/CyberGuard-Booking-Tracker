/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.cybershieldbookingtracker;

import java.util.*;

/**
 * Author: Angela C Purpose: provides security services for various clients(e.g
 * banks, hospitals, small business enterprises) that need help with securing
 * their sensitive information from malicious attacks Start Date: 2026-12-09
 */
public class CyberShieldBookingTracker {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Booking> bookings = new ArrayList<>();
        boolean exitMenu = false;

        while (!exitMenu) {
            System.out.println("""
                               
                               ---- CYBERSHIELD BOOKING & RATE MENU ----
                               1. Create New Service Booking
                               2. Display All Bookings
                               3. View Services Offered
                               4. Add Service(s) to Existing Quote
                               5. Remove Service(s) from Existing Quote
                               6. Reschedule a Booking
                               7. Delete a Booking
                               8. Exit
                               """);

            System.out.print("Select an option (1-8): ");

            if (!sc.hasNextInt()) {
                System.out.println("Invalid selection. Please enter a number");
                sc.nextLine();
                continue;
            }

            int menuChoice = sc.nextInt();
            sc.nextLine();

            switch (menuChoice) {
                case 1:
                    Booking.createBooking(sc, bookings);
                    break;

                case 2:
                    Booking.displayAllBookings(bookings);
                    break;

                case 3:
                    Booking.displayServicesOffered();
                    break;

                case 4:
                   Booking.addServicesToExistingBooking(sc, bookings);
                   break;
                   
                case 5:
                    Booking.removeServicesFromExistingBooking(sc, bookings);
                    break;
                    
                case 6:
                    Booking.rescheduleBooking(sc, bookings);
                    break;
                    
                case 7:
                    Booking.deleteBooking(sc, bookings);
                    break;
                    
                case 8:
                    exitMenu = true;
                    System.out.println("Exiting CyberShield Booking & Rate Tracker. Goodbye!");
                    break;

                default:
                    System.out.println("Invalid Selection. Please choose between option 1 to 8.");
                    break;
            }

        }
        sc.close();
    }
}
