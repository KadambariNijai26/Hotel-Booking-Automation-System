
package com.hotel.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage {

    WebDriver driver;

    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    public String getTitle() {
        return driver.getTitle();
    }

    public boolean verifyBookingForm() {

        return driver.findElement(By.id("name")).isDisplayed()
            && driver.findElement(By.id("email")).isDisplayed()
            && driver.findElement(By.id("phone")).isDisplayed();
    }
}

