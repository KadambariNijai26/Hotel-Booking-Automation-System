
package com.hotel.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;

public class BookingPage {

    WebDriver driver;

    public BookingPage(WebDriver driver) {
        this.driver = driver;
    }

    public void enterCustomerDetails(
        String name, String email, String phone,
        String roomType, String checkin, String checkout) {

        driver.findElement(By.id("name")).clear();
        driver.findElement(By.id("name")).sendKeys(name);

        driver.findElement(By.id("email")).clear();
        driver.findElement(By.id("email")).sendKeys(email);

        driver.findElement(By.id("phone")).clear();
        driver.findElement(By.id("phone")).sendKeys(phone);

        Select room = new Select(
            driver.findElement(By.id("room"))
        );

        room.selectByVisibleText(roomType);

        // Set Check-in and Check-out dates
        JavascriptExecutor js = (JavascriptExecutor) driver;

        js.executeScript(
            "document.getElementById('checkin').value = arguments[0];",
            checkin
        );

        js.executeScript(
            "document.getElementById('checkout').value = arguments[0];",
            checkout
        );

        // Trigger change events
        js.executeScript(
            "document.getElementById('checkin').dispatchEvent(new Event('change', {bubbles:true}));" +
            "document.getElementById('checkout').dispatchEvent(new Event('change', {bubbles:true}));"
        );
    }

    public void clickBookNow() {

        driver.findElement(
            By.xpath("//button[@type='submit']")
        ).click();
    }

    public boolean isBookingSuccessful() {

        WebDriverWait wait = new WebDriverWait(
            driver, Duration.ofSeconds(10)
        );

        return wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.id("confirmation")
            )
        ).isDisplayed();
    }
}
