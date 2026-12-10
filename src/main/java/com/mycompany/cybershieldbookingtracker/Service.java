/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Enum.java to edit this template
 */
package com.mycompany.cybershieldbookingtracker;

/**
 *
 * @author User
 */
public enum Service {

    PENETRATION_TESTING("Real-world simulation cyberattacks on systems and networks to find and exploit security weaknesses before hackers do.", 
            25000.00),
    VULNERABILITY_ASSESSMENT("In-depth scanning and assessment of your IT infastructure to identify, rank, and report security vulnerabilities", 
            15000.00),
    SECURITY_AUDIT("Full review of your security policies, controls and compliance to ensure your business meets industry standards.",
            18000.00),
    INCIDENT_RESPONSE("Rapid containment, investigation, and recovery support to minimize damage during active cyberattack.",
            30000.00),
    EMPLOYEE_TRAINING("Interactive staff training on phishing, password security, and safe online habits to reduce human error",
            12000.00);

    private final String description;
    private final double baseRate;

    Service(String description, double baseRate) {
        this.description = description;
        this.baseRate = baseRate;
    }

    public double getBaseRate() {
        return baseRate;
    }

    public String getDescription() {
        return description;
    }

}
