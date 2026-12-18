
package com.hotel.tests;

import com.hotel.base.BaseTest;
import com.hotel.pages.BookingPage;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class MultipleCustomerTest extends BaseTest {

    @DataProvider(name = "customerData")
    public Object[][] getCustomerData() {

        return new Object[][] {

            {"Kadambari", "kadambari@gmail.com", "9876543210",
                "Deluxe Room", "2026-12-19", "2026-12-20"},

            {"Ankit", "ankit@gmail.com", "9876543211",
                "Standard Room", "2026-12-19", "2026-12-20"},

            {"Ritika", "Ritika@gmail.com", "9876555612",
                " Deluxe Room", "2026-12-19", "2026-12-21"},
                
                {"Sarth", "Sarth@gmail.com", "9034563127",
                    " Standard Room", "2026-12-19", "2026-12-21"},
                
                {"Aditi", "Aditi@gmail.com", "9876673152",
                    "Deluxe Room", "2026-12-19", "2026-12-21"},
                
                {"Rahul", "Rahul@gmail.com", "9876567890",
                    "Standard Room", "2026-12-19", "2026-12-21"}
        };
    }

    @Test(dataProvider = "customerData")
    public void bookMultipleCustomers(
        String name, String email, String phone,
        String room, String checkin, String checkout)
        throws InterruptedException {

        BookingPage booking = new BookingPage(driver);

        booking.enterCustomerDetails(
            name, email, phone, room, checkin, checkout
        );

        Thread.sleep(1000);

        booking.clickBookNow();

        Thread.sleep(1000);

        Assert.assertTrue(
            booking.isBookingSuccessful(),
            "Booking failed for " + name
        );

        DateTimeFormatter formatter =
            DateTimeFormatter.ofPattern("dd-MM-yyyy");

        String formattedCheckin =
            LocalDate.parse(checkin).format(formatter);

        String formattedCheckout =
            LocalDate.parse(checkout).format(formatter);

        System.out.println("------------------------");
        System.out.println("Booking Successful");
        System.out.println("Customer: " + name);
        System.out.println("Email: " + email);
        System.out.println("Phone: " + phone);
        System.out.println("Room: " + room);
        System.out.println("Check-in: " + formattedCheckin);
        System.out.println("Check-out: " + formattedCheckout);
        System.out.println("------------------------");
    }
}
