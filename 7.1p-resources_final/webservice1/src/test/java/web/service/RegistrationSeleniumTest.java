package web.service;

import org.junit.Assert;
import org.junit.Test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class RegistrationSeleniumTest {

    private static final String REG_PAGE = "http://localhost:8082/reg";

    private WebDriver getDriver() {

        System.setProperty("webdriver.chrome.driver", "/usr/local/bin/chromedriver");

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        return driver;
    }

    private void sleep(int seconds) {

        try {
            Thread.sleep(seconds * 1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    private void performRegistration(String firstName,
                                     String lastName,
                                     String email,
                                     String username,
                                     String password,
                                     String confirmPassword,
                                     String dob,
                                     String phone,
                                     String expectedTitle) {

        WebDriver driver = getDriver();

        try {

            driver.get(REG_PAGE);

            sleep(2);

            driver.findElement(By.id("firstName")).clear();
            driver.findElement(By.id("firstName")).sendKeys(firstName);

            driver.findElement(By.id("lastName")).clear();
            driver.findElement(By.id("lastName")).sendKeys(lastName);

            driver.findElement(By.id("email")).clear();
            driver.findElement(By.id("email")).sendKeys(email);

            driver.findElement(By.id("username")).clear();
            driver.findElement(By.id("username")).sendKeys(username);

            driver.findElement(By.id("password")).clear();
            driver.findElement(By.id("password")).sendKeys(password);

            driver.findElement(By.id("confirmPassword")).clear();
            driver.findElement(By.id("confirmPassword")).sendKeys(confirmPassword);

            driver.findElement(By.id("dob")).clear();
            driver.findElement(By.id("dob")).sendKeys(dob);

            driver.findElement(By.id("phone")).clear();
            driver.findElement(By.id("phone")).sendKeys(phone);

            driver.findElement(By.cssSelector("input[type='submit']")).click();

            sleep(2);

            Assert.assertEquals(expectedTitle, driver.getTitle());

        } finally {

            driver.quit();
        }
    }

    // Selenium Test 1: Valid registration
    @Test
    public void testRegistrationSuccess() {

        performRegistration(
                "Kartikey",
                "Sharma",
                "kartikey@example.com",
                "kartikey",
                "password123",
                "password123",
                "2005-04-02",
                "0412345678",
                "success"
        );
    }

    // Selenium Test 2: Invalid email
    @Test
    public void testRegistrationInvalidEmail() {

        performRegistration(
                "Kartikey",
                "Sharma",
                "wrongemail",
                "kartikey",
                "password123",
                "password123",
                "2005-04-02",
                "0412345678",
                "fail"
        );
    }

    // Selenium Test 3: Password mismatch
    @Test
    public void testRegistrationPasswordMismatch() {

        performRegistration(
                "Kartikey",
                "Sharma",
                "kartikey@example.com",
                "kartikey",
                "password123",
                "password999",
                "2005-04-02",
                "0412345678",
                "fail"
        );
    }

    // Selenium Test 4: Password too short
    @Test
    public void testRegistrationShortPassword() {

        performRegistration(
                "Kartikey",
                "Sharma",
                "kartikey@example.com",
                "kartikey",
                "123",
                "123",
                "2005-04-02",
                "0412345678",
                "fail"
        );
    }

    // Selenium Test 5: Invalid phone number
    @Test
    public void testRegistrationInvalidPhone() {

        performRegistration(
                "Kartikey",
                "Sharma",
                "kartikey@example.com",
                "kartikey",
                "password123",
                "password123",
                "2005-04-02",
                "12345",
                "fail"
        );
    }

    // Selenium Test 6: Empty form
    @Test
    public void testRegistrationEmptyFields() {

        performRegistration(
                "",
                "",
                "",
                "",
                "",
                "",
                "",
                "",
                "fail"
        );
    }
}