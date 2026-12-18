
package com.hotel.tests;

import com.hotel.base.BaseTest;
import com.hotel.pages.HomePage;

import org.testng.Assert;
import org.testng.annotations.Test;

public class HotelBookingTest extends BaseTest {

    @Test(priority = 1)
    public void verifyTitle() {

        HomePage home = new HomePage(driver);

        Assert.assertTrue(
            home.getTitle().contains("Hotel Booking")
        );

        System.out.println("Title Verified");
    }

    @Test(priority = 2)
    public void verifyBookingForm() {

        HomePage home = new HomePage(driver);

        Assert.assertTrue(home.verifyBookingForm());

        System.out.println("Booking Form Verified");
    }
}
