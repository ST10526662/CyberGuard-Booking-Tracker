/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package com.mycompany.cybershieldbookingtracker;

import java.util.List;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 *
 * @author User
 */
public class BookingTest {

    public BookingTest() {
    }

    @Test
    public void testNormal_Price() {
        Client smallOrg = new Client("SmallCo", "Alex", "alex@smallco.co.za", 50);
        Booking booking = new Booking(smallOrg, Service.SECURITY_AUDIT, "15 Dec 2026", false);

        assertEquals(18000.00, booking.getTotalRate(), 0.001);
    }

    @Test
    public void testUrgent_Price_addMultiplier() {
        Client smallOrg = new Client("SmallCo", "Alex", "alex@smallco.co.za", 50);
        Booking booking = new Booking(smallOrg, Service.VULNERABILITY_ASSESSMENT, "15 Dec 2026", true);

        //15000.00 * 1.25 = 18750.00
        assertEquals(18750.00, booking.getTotalRate(), 0.001);

    }

    @Test
    public void testLargeOrgWithOver100Employees_add3500Charge() {
        Client largeOrg = new Client("BigCorp", "Sam", "sam@bigcorp.co.za", 101);
        Booking booking = new Booking(largeOrg, Service.EMPLOYEE_TRAINING, "15 Dec 2026", false);

        //12000.00 + 3500.00 = 15500.00
        assertEquals(15500.00, booking.getTotalRate(), 0.001);

    }

    @Test
    public void testLargeOrgWithUrgentBooking() {
        Client largeOrg = new Client("EnterpriseShield", "Tshepo", "tshepo@ent.co.za", 250);
        Booking booking = new Booking(largeOrg, Service.PENETRATION_TESTING, "15 Dec 2026", true);

        //(25000.00 * 1.25) + 3500.00 = 31250.00 + 3500.00 = 34750.00
        assertEquals(34750.00, booking.getTotalRate(), 0.001);

    }

    @Test
    public void testAddAndRemoveServicesFeatures() {
        Client client = new Client("MidOrg", "Lindiwe", "lindiwe@midorg.co.za", 60);
        Booking booking = new Booking(client, Service.SECURITY_AUDIT, "18 Dec 2026", false);

        booking.addService(Service.EMPLOYEE_TRAINING); //18000 + 12000 = 30000
        assertEquals(30000.00, booking.getTotalRate(), 0.001);

        assertTrue(booking.removeService(Service.EMPLOYEE_TRAINING));
        assertEquals(18000.00, booking.getTotalRate(), 0.001);

    }

    @Test
    public void testRescheduleBookingDate() {
        Client client = new Client("MidOrg", "Lindiwe", "lindiwe@midorg.co.za", 60);
        Booking booking = new Booking(client, Service.SECURITY_AUDIT, "18 Dec 2026", false);

        booking.rescheduleBooking("28 Dec 2026");
        assertEquals("28 Dec 2026", booking.getDate());

    }

    @Test
    public void testisDateTaken() {
        Client c1 = new Client("AlphaSec", "Neo", "neo@alphasec.co.za", 40);
        Client c2 = new Client("BetaFin", "Zane", "zane@betafin.co.za", 90);
        List<Booking> list = new java.util.ArrayList<>();
        list.add(new Booking(c1, Service.SECURITY_AUDIT, "20 Dec 2026", false));

        assertTrue(Booking.isDateTaken(list, "20 Dec 2026"));
        assertTrue(Booking.isDateTaken(list, "20 Dec 2026"));
        assertFalse(Booking.isDateTaken(list, "21 Dec 2026"));
        assertFalse(Booking.isDateTaken(list, "20 Dec 2026", list.get(0)));

    }
}
