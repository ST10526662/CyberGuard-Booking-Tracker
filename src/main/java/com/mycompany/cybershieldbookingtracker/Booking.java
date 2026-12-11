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
    private List<Service> services;
    private String date;
    private boolean isUrgent;
    private double totalRate;

    //constructor for a single initial service
    public Booking(Client client, Service initialService, String date, boolean isUrgent) {
        this.client = client;
        this.services = new ArrayList<>();
        if (initialService != null) {
            this.services.add(initialService);
        }
        this.date = date;
        this.isUrgent = isUrgent;
        this.totalRate = calculateRate();

    }

    //Constructor for one or more initial services
    public Booking(Client client, List<Service> initialServices, String date, boolean isUrgent) {
        this.client = client;
        this.services = (initialServices != null) ? new ArrayList<>(initialServices) : new ArrayList<>();
        this.date = date;
        this.isUrgent = isUrgent;
        this.totalRate = calculateRate();
    }

    public double getNormalPrice() {
        double sum = 0.0;
        for (Service s : services) {
            sum += s.getBaseRate();
        }
        return sum;
    }

    public final double calculateRate() {
        double rate = getNormalPrice();
        if (isUrgent) {
            rate *= URGENT_MULTIPLIER;
        }
        if (client != null && client.getNumberOfEmployees() > LARGE_ORG_THRESHOLD) {
            rate += LARGE_ORG_ADDITIONAL_CHARGE;

        }
        this.totalRate = rate;

        return this.totalRate;
    }

    public boolean addService(Service service) {
        if (service == null) {
            return false;
        }
        services.add(service);
        calculateRate();
        return true;
    }

    public boolean removeService(Service service) {
        if (service == null || services.size() <= 1) {
            return false;
        }
        boolean removed = services.remove(service);
        if (removed) {
            calculateRate();

        }
        return removed;
    }

    public boolean removeServiceAt(int index) {
        if (services.size() <= 1 || index < 0 || index >= services.size()) {
            return false;
        }
        services.remove(index);
        calculateRate();
        return true;
    }

    public void rescheduleBooking(String newDate) {
        this.date = newDate;
    }

    public void showBooking() {
        System.out.println("\n--- Booking Summary ---");
        System.out.println("Client              : " + client.getCompanyName());
        System.out.println("Contact Person      : " + client.getContactPerson());
        System.out.println("Email               : " + client.getEmail());
        System.out.println("Employees           : " + client.getNumberOfEmployees());
        System.out.println("Services            :");
        for (int i = 0; i < services.size(); i++) {
            Service s = services.get(i);
            System.out.println("   " + (i + 1) + ". " + s.name() + " (R" + String.format("%.2f", s.getBaseRate()) + ")");

        }
        System.out.println("Normal Subtotal : R" + String.format("%.2f", getNormalPrice()));
        System.out.println("Scheduled Date  : " + date);
        System.out.println("Urgent Priority : " + (isUrgent ? "Yes (x1.25)" : "No"));
        System.out.println("Total Quote     : R" + String.format("%.2f", totalRate));

    }

    //interactive menu workflow helper methods
    public static void displayServicesOffered() {
        System.out.println("\n=== CYBERSHIELD SERVICES ====");
        Service[] allServices = Service.values();
        for (int i = 0; i < allServices.length; i++) {
            Service s = allServices[i];
            System.out.println((i + 1) + ". " + s.name() + " (Base Rate: R" + String.format("%.2f", s.getBaseRate()) + ")");
            System.out.println("   " + s.getDescription());
            System.out.println();

        }
        System.out.println("\nPricing Notes:");
        System.out.println(" - Urgent Bookings apply a 1.25x multiplier on service rates.");
        System.out.println(" - Organizations with more than 100 employees include a R3,500.00 charge.");

    }

    public static void createBooking(Scanner sc, List<Booking> bookings) {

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
            return;
        }
        int employees = sc.nextInt();
        sc.nextLine();
        Client client = new Client(company, contact, email, employees);
        List<Service> selectedServices = new ArrayList<>();

        //add one or more services to the quote
        boolean addingServices = true;
        while (addingServices) {
            Service chosen = promptForService(sc);
            if (chosen == null) {
                if (selectedServices.isEmpty()) {
                    System.out.println("At least one service is required. Booking cancelled.");
                    return;
                }
                break;
            }
            selectedServices.add(chosen);

            System.out.print("Add another service to this quote? (yes/no): ");
            String more = sc.nextLine().trim();
            addingServices = more.equalsIgnoreCase("yes");
        }
        String date = "";
        while (true) {
            System.out.print("Enter booking date(e.g. 15 Dec 2026): ");
            date = sc.nextLine().trim();

            if (date.isBlank()) {
                System.out.println("Booking date cannot be blank. Please enter a date.");
            } else if (isDateTaken(bookings, date)) {
                System.out.println("Sorry, \"" + date + "\" is already booked. Please choose another date.");
            } else {
                break;
            }
        }

        System.out.println("Is this urgent? (yes/no): ");
        boolean urgent = sc.nextLine().trim().equalsIgnoreCase("yes");

        Booking booking = new Booking(client, selectedServices, date, urgent);
        bookings.add(booking);
        booking.showBooking();
    }

    public static void addServicesToExistingBooking(Scanner sc, List<Booking> bookings) {
        Booking target = selectBooking(sc, bookings);
        if (target == null) {
            return;
        }
        boolean keepAdding = true;
        while (keepAdding) {
            Service chosen = promptForService(sc);
            if (chosen == null) {
                break;
            }
            target.addService(chosen);
            System.out.println("Added " + chosen.name() + ". Updated Quote: R" + String.format("%.2f", target.getTotalRate()));

            System.out.print("Add another service? (yes/no): ");
            keepAdding = sc.nextLine().trim().equalsIgnoreCase("yes");
        }
    }

    public static void removeServicesFromExistingBooking(Scanner sc, List<Booking> bookings) {
        Booking target = selectBooking(sc, bookings);
        if (target == null) {
            return;
        }
        boolean keepRemoving = true;
        while (keepRemoving) {
            if (target.getServices().size() <= 1) {
                System.out.println("Cannot remove the last service. A booking must have at least one service.");
                break;
            }

            System.out.println("\nCurrent Services on " + target.getClient().getCompanyName() + "'s Booking:");
            List<Service> current = target.getServices();
            for (int i = 0; i < current.size(); i++) {
                System.out.println((i + 1) + ". " + current.get(i).name() + "(R" + String.format("%.2f", current.get(i).getBaseRate()) + ")");

            }
            System.out.println("Select service number to remove (1-" + current.size() + "): ");
            if (!sc.hasNextInt()) {
                System.out.println("Invalid number.");
                sc.nextLine();
                continue;
            }
            int idx = sc.nextInt();
            sc.nextLine();

            if (target.removeServiceAt(idx - 1)) {
                System.out.println("Service removed. Updated Quote: R" + String.format("%.2f", target.getTotalRate()));

            } else {
                System.out.println("Invalid Selected.");
            }
            if (target.getServices().size() <= 1) {
                System.out.println("Only one service remains; stopping removal.");
                break;
            }

            System.out.print("Remove another service from this quote? (yes/no): ");
            keepRemoving = sc.nextLine().trim().equalsIgnoreCase("yes");
        }
    }

    public static void rescheduleBooking(Scanner sc, List<Booking> bookings) {
        Booking target = selectBooking(sc, bookings);
        if (target == null) {
            return;
        }
        System.out.print("Enter new booking date (e.g. 22 Dec 2026): ");
        String newDate = sc.nextLine().trim();
        if (newDate.isBlank()) {
            System.out.println("Date cannot be blank. Reschedule cancelled.");
            return;
        }
        if(isDateTaken(bookings, newDate, target)){
            System.out.println("Sorry, \"" + newDate + "\" is already booked. Reschedule cancelled.");
            return;
        }
        target.rescheduleBooking(newDate);
        System.out.println("Booking rescheduled to " + target.getDate() + ".");
    }

    public static void deleteBooking(Scanner sc, List<Booking> bookings) {
        if (bookings.isEmpty()) {
            System.out.println("\nNo bookings to delete.");
            return;
        }
        listBookingHeaders(bookings);
        System.out.println("Enter booking number to delete (1-" + bookings.size() + "): ");
        if (!sc.hasNextInt()) {
            System.out.println("Invalid selection.");
            sc.nextLine();
            return;
        }
        int choice = sc.nextInt();
        sc.nextLine();

        if (choice < 1 || choice > bookings.size()) {
            System.out.println("Booking number out of range.");
            return;
        }
        Booking removed = bookings.remove(choice - 1);
        System.out.println("Deleted booking for " + removed.getClient().getCompanyName() + " (" + removed.getDate() + ").");
    }

    public static void displayAllBookings(List<Booking> bookings) {
        if (bookings.isEmpty()) {
            System.out.println("\nNo bookings recorded yet.");
            return;
        }
        System.out.println("\n==== RECORDED BOOKINGS (" + bookings.size() + ") ====");
        double totalPipeline = 0.0;
        for (int i = 0; i < bookings.size(); i++) {
            System.out.println("\n[Booking #" + (i + 1) + "]");
            Booking b = bookings.get(i);
            b.showBooking();
            totalPipeline += b.getTotalRate();

        }
        System.out.println(String.format("\nTotal Quoted Value Across All Bookings: R%.2f", totalPipeline));
    }

    private static Service promptForService(Scanner sc) {
        Service[] services = Service.values();
        System.out.println("\nChoose a service:");
        for (int i = 0; i < services.length; i++) {
            System.out.println((i + 1) + ". " + services[i].name() + " - R" + String.format("%.2f", services[i].getBaseRate()));

        }
        System.out.print("Choice (1-" + services.length + "): ");
        if (!sc.hasNextInt()) {
            System.out.println("Invalid Input. Please enter a number.");
            sc.nextLine();
            return null;
        }
        int choice = sc.nextInt();
        sc.nextLine();

        if (choice < 1 || choice > services.length) {
            System.out.println("Choice out of range.");
            return null;
        }
        return services[choice - 1];
    }

    private static Booking selectBooking(Scanner sc, List<Booking> bookings) {
        if (bookings.isEmpty()) {
            System.out.println("\nNo bookings avaliable.");
            return null;
        }
        listBookingHeaders(bookings);
        System.out.println("Select booking number (1-" + bookings.size() + "): ");
        if (!sc.hasNextInt()) {
            System.out.println("Invalid input.");
            sc.nextLine();
            return null;
        }
        int num = sc.nextInt();
        sc.nextLine();

        if (num < 1 || num > bookings.size()) {
            System.out.println("Booking number out of range.");
            return null;
        }
        return bookings.get(num - 1);
    }

    private static void listBookingHeaders(List<Booking> bookings) {
        System.out.println("\n--- Select a Booking ---");
        for (int i = 0; i < bookings.size(); i++) {
            Booking b = bookings.get(i);
            System.out.println((i + 1) + ". " + b.getClient().getCompanyName()
                    + " | Date: " + b.getDate()
                    + " | Services: " + b.getServices()
                    + " | Quote: R" + String.format("%.2f", b.getTotalRate()));

        }
    }

    public static boolean isDateTaken(List<Booking> bookings, String date) {
        return isDateTaken(bookings, date, null);
    }

    public static boolean isDateTaken(List<Booking> bookings, String date, Booking ignoreBooking) {
        if (bookings == null || date == null || date.isBlank()) {
            return false;
        }
        String normalizedTarget = date.trim();
        for (Booking b : bookings) {
            if (b == ignoreBooking || b.getDate() == null) {
                continue;
            }
            if (b.getDate().trim().equalsIgnoreCase(normalizedTarget)) {
                return true;
            }
        }
        return false;
    }

    public Client getClient() {
        return client;
    }

    public List<Service> getServices() {
        return services;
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
