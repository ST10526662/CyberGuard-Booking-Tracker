/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.cybershieldbookingtracker;

import java.util.*;

/**
 *
 * @author User
 */
//created a class for the client to book a service
public class Booking {

    private static final double URGENT_MULTIPLIER = 1.25;
    private static final double LARGE_ORG_ADDITIONAL_CHARGE = 3500.00;
    private static final double LARGE_ORG_THRESHOLD = 100;

    private Client client;
    private Service service;
    private String date;
    private boolean isUrgent;
    private double totalRate;

    public Booking(Client client, Service service, String date, boolean isUrgent) {
        this.client = client;
        this.service = service;
        this.date = date;
        this.isUrgent = isUrgent;
        this.totalRate = calculateRate();

    }

    public final double calculateRate() {
        double rate = service.getBaseRate();

        if (client != null && client.getNumberOfEmployees() > LARGE_ORG_THRESHOLD) {
            rate += LARGE_ORG_ADDITIONAL_CHARGE;

        }
        if (isUrgent) {
            rate *= URGENT_MULTIPLIER;
        }
        return rate;
    }

    public void showBooking() {
        System.out.println("\n--- Booking Confirmation ---");
        System.out.println("Client              : " + client.getCompanyName());
        System.out.println("Contact Person      : " + client.getContactPerson());
        System.out.println("Email               : " + client.getEmail());
        System.out.println("Employees           : " + client.getNumberOfEmployees());
        System.out.println("Service Booked      : " + service.name());
        System.out.println("Scheduled Date      : " + date);
        System.out.println("Urgent Priority     : " + (isUrgent ? "Yes (+25%)" : "No") + "\n");
        System.out.println(String.format("Total Quote         : R%.2f", totalRate));

    }

    public static void displayServicesOffered() {
        System.out.println("\n=== CYBERSHIELD SERVICES ====");
        Service[] services = Service.values();
        for (int i = 0; i < services.length; i++) {
            Service s = services[i];
            System.out.println((i + 1) + ". " + s.name() + " (Base Rate: R" + String.format("%.2f", s.getBaseRate()) + ")");
            System.out.println("   " + s.getDescription());
            System.out.println();

        }
        System.out.println("\nPricing Notes:");
        System.out.println(" - Organizations with greater than 100 employees include R3 500.00 additional charge");
        System.out.println(" - Urgent bookings apply a 1.25x (+25%) priority multiplier.");

    }

    public static void createBooking(Scanner sc, List<Booking> bookings) {
        Client client = null;
        Service selected = null;
        boolean validDetails = false;

        while (!validDetails) {
            System.out.println("\n--- Client & Service Details ---");

            System.out.print("Enter company name: ");
            String company = sc.nextLine().trim();

            System.out.print("Enter contact person: ");
            String contact = sc.nextLine().trim();

            System.out.print("Enter email: ");
            String email = sc.nextLine().trim();

            System.out.print("Enter number of employees: ");
            if (!sc.hasNextInt()) {
                System.out.println("Invalid number of employees. Please start over.");
                sc.nextLine();
                continue;
            }
            int employees = sc.nextInt();
            sc.nextLine();

            if (company.isBlank() || !company.matches(".*[a-zA-Z].*")) {
                System.out.println("Invalid company name. Please enter text containing letters.");
                continue;
            }
            if (contact.isBlank() || !contact.matches(".*[a-zA-Z].*")) {
                System.out.println("Invalid contact person. Please enter text containing letters.");
                continue;
            }
            if (email.isBlank() || !email.contains("@") || !email.contains(".")) {
                System.out.println("Invalid email address. Please enter a valid email (e.g. name@company.co.za).");
                continue;
            }
            if (employees <= 0) {
                System.out.println("Number of employees must be greater than zero.");
                continue;
            }
            Service[] services = Service.values();
            System.out.println("\nChoose a service: ");
            for (int i = 0; i < services.length; i++) {
                System.out.println((i + 1) + ". " + services[i].name() + " - R" + String.format("%.2f", services[i].getBaseRate()));

            }
            System.out.print("Choice (1-" + services.length + "): ");
            if (!sc.hasNextInt()) {
                System.out.println("Invalid service choice. Enter a number between 1 and " + services.length + ".");
                sc.nextLine();
                continue;
            }
            int choice = sc.nextInt();
            sc.nextLine();

            if (choice < 1 || choice > services.length) {
                System.out.println("Choice out of range. Please select 1 to " + services.length + ".");
                continue;
            }

            client = new Client(company, contact, email, employees);
            selected = services[choice - 1];
            validDetails = true;

        }

        System.out.print("Enter booking date(e.g. 15 Dec 2026): ");
        String date = sc.nextLine().trim();

        System.out.println("Is this urgent? (yes/no): ");
        boolean urgent = sc.nextLine().trim().equalsIgnoreCase("yes");

        Booking booking = new Booking(client, selected, date, urgent);
        bookings.add(booking);
        booking.showBooking();
    }

    public static void displayAllBookings(List<Booking> bookings) {
        if (bookings.isEmpty()) {
            System.out.println("\nNo bookings recorded yet.");
            return;
        }
        System.out.println("\n==== RECORDED BOOKINGS (" + bookings.size() + ") ====");
        double totalPipeline = 0.0;
        for (Booking b : bookings) {
            b.showBooking();
            totalPipeline += b.getTotalRate();

        }
        System.out.println(String.format("\nTotal Quoted Value Across All Bookings: R%.2f", totalPipeline));
    }

    public Client getClient() {
        return client;
    }

    public Service getService() {
        return service;
    }

    public String getDate() {
        return date;
    }

    public boolean isIsUrgent() {
        return isUrgent;
    }

    public double getTotalRate() {
        return totalRate;
    }

}
