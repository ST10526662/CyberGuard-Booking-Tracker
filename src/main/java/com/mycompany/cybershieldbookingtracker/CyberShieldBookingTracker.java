/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.cybershieldbookingtracker;

import javax.swing.JOptionPane;

/**
 * Author: Angela C Purpose: provides security services for various clients(e.g
 * banks, hospitals, small business enterprises) that need help with securing
 * their sensitive information from malicious attacks Start Date: 2026-12-09
 */
public class CyberShieldBookingTracker {

    public static void main(String[] args) {
        System.out.println("====================================================");
        System.out.println("  CYBERSHIELD SOLUTIONS  - BOOKINGS & RATES  ");
        System.out.println("====================================================");
        System.out.println("System Status : Online(v0.2 Domain Model)");
        System.out.println("Core Services : Penetration Testing| Incident Response| Vulnerability Assessment | Cybersecurity Training");
        System.out.println();

        JOptionPane.showMessageDialog(null, "Welcome to CyberShield Booking & Rate Tracker!\nEnvironment initialized successfully.",
                "CyberShield System Notice",
                JOptionPane.INFORMATION_MESSAGE);

        //1.create a sample client
        Client client1 = new Client("Apex FinTech(Pty) Ltd", "Thato Mokoena", "thato@apexfintech.co.za", 145);

        //2. create a booking using the service
        Booking booking1 = new Booking(client1, Service.PENETRATION_TESTING, "2026-12-18", true);

        //.3 Display the summary in the console
     String clientSummary = "Client              : " + booking1.getClient().getCompanyName()+ "\n" 
                          + "Contact Person      : " + booking1.getClient().getContactPerson() + "\n"
                          + "Employess           : " + booking1.getClient().getNumberOfEmployees() + "\n"
                          + "Service Booked      : " + booking1.getService() + "\n"
                          + "Scheduled Date      : " + booking1.getDate() + "\n"
                          + "Urgent Priority     : " + (booking1.isIsUrgent() ? "Yes (+25%)" : "No") + "\n"
                          + String.format("Total Quote           : R%.2f", booking1.getTotalRate());
        System.out.println(clientSummary);
        
        //4. display confirmation popup notification
        JOptionPane.showMessageDialog(null, "Booking Created Successfully!\n\n" + clientSummary, "CyberShield Booking Confirmation", JOptionPane.INFORMATION_MESSAGE);

    }

}
