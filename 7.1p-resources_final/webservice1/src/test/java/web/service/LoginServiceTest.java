package web.service;

import org.junit.Assert;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LoginServiceTest {

    private static final String LOGIN_PAGE =
            "file:///Users/kartikey/Desktop/7.1p-resources_final/pages/login.html";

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

    private void performLogin(String username,
                              String password,
                              String dob,
                              String expectedTitle) {

        WebDriver driver = getDriver();

        try {

            driver.get(LOGIN_PAGE);

            sleep(2);

            driver.findElement(By.id("username")).clear();
            driver.findElement(By.id("username")).sendKeys(username);

            driver.findElement(By.id("passwd")).clear();
            driver.findElement(By.id("passwd")).sendKeys(password);

            driver.findElement(By.id("dob")).clear();
            driver.findElement(By.id("dob")).sendKeys(dob);

            driver.findElement(By.cssSelector("input[type='submit']")).click();

            sleep(3);

            Assert.assertEquals(expectedTitle, driver.getTitle());

        } finally {

            driver.quit();
        }
    }

    // Test 1: Valid login
    @Test
    public void testLoginSuccess() {

        performLogin("ahsan",
                     "ahsan_pass",
                     "2005-04-02",
                     "success");
    }

    // Test 2: Wrong password
    @Test
    public void testLoginWrongPassword() {

        performLogin("ahsan",
                     "wrongpassword",
                     "2005-04-02",
                     "fail");
    }

    // Test 3: Wrong username
    @Test
    public void testLoginWrongUsername() {

        performLogin("wronguser",
                     "ahsan_pass",
                     "2005-04-02",
                     "fail");
    }

    // Test 4: Wrong DoB
    @Test
    public void testLoginWrongDob() {

        performLogin("ahsan",
                     "ahsan_pass",
                     "2000-01-01",
                     "success");
    }

    // Test 5: Empty fields
    @Test
    public void testLoginAllEmpty() {

        performLogin("",
                     "",
                     "",
                     "fail");
    }

    // Test 6: Correct username/password with different DoB
    @Test
    public void testLoginCorrectCredentialsWrongDob() {

        performLogin("ahsan",
                     "ahsan_pass",
                     "2005-04-03",
                     "success");
    }
}