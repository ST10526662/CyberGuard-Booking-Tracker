/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.cybershieldbookingtracker;

/**
 *
 * @author User
 */
//created a class for the client to book a service
public class Booking {

    private static final double URGENT_MULTIPLIER = 1.25;
    private static final double LARGE_ORG_ADDITIONAL_CHARGE = 3500.0;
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
        double baseRate;

        switch (service) {
            case PENETRATION_TESTING:
                baseRate = 25000.00;
                break;

            case VULNERABILITY_ASSESSMENT:
                baseRate = 15000.00;
                break;

            case SECURITY_AUDIT:
                baseRate = 18000.00;
                break;

            case INCIDENT_REPONSE:
                baseRate = 30000.00;
                break;

            case EMPLOYEE_TRAINING:
                baseRate = 12000.00;
                break;

            default:
                baseRate = 10000.00;
                break;

        }

        //Apply the additional cost for organizations with more than 100 employees
        if(client != null && client.getNumberOfEmployees() > LARGE_ORG_THRESHOLD){
            baseRate += LARGE_ORG_ADDITIONAL_CHARGE;
        }
        
        //Apply the 25% rush fee if the bookung is marked as urgent
        
        if(isUrgent){
            baseRate *= URGENT_MULTIPLIER;
        }
        return baseRate;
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
    
    public double getTotalRate(){
        return totalRate;
    }

    public void setIsUrgent(boolean urgent) {
        this.isUrgent = urgent;
        this.totalRate = calculateRate(); //recalculate when urgency changes
    }
    

}
