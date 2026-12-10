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
//creating the client class that allows the company to hire cybershield solutions
public class Client {

    private String companyName;
    private String contactPerson;
    private String email;
    private int numberOfEmployees;

    public Client(String companyName, String contactPerson, String email, int numberOfEmployees) {
        this.companyName = companyName;
        this.contactPerson = contactPerson;
        this.email = email;
        this.numberOfEmployees = numberOfEmployees;
    }

    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public String getContactPerson() {
        return contactPerson;
    }

    public void setContactPerson(String contactPerson) {
        this.contactPerson = contactPerson;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public int getNumberOfEmployees() {
        return numberOfEmployees;
    }

    public void setNumberOfEmployees(int numberOfEmployees) {
        this.numberOfEmployees = numberOfEmployees;
    }

}
