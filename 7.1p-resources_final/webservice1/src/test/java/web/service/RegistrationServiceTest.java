package web.service;

import org.junit.Assert;
import org.junit.Test;

public class RegistrationServiceTest {

    @Test
    public void testValidRegistration() {

        boolean result = RegistrationService.register(
                "Kartikey",
                "Sharma",
                "kartikey@example.com",
                "kartikey",
                "password123",
                "password123",
                "2005-04-02",
                "0412345678"
        );

        Assert.assertTrue(result);
    }

    @Test
    public void testInvalidEmail() {

        boolean result = RegistrationService.register(
                "Kartikey",
                "Sharma",
                "wrongemail",
                "kartikey",
                "password123",
                "password123",
                "2005-04-02",
                "0412345678"
        );

        Assert.assertFalse(result);
    }

    @Test
    public void testPasswordMismatch() {

        boolean result = RegistrationService.register(
                "Kartikey",
                "Sharma",
                "kartikey@example.com",
                "kartikey",
                "password123",
                "password999",
                "2005-04-02",
                "0412345678"
        );

        Assert.assertFalse(result);
    }

    @Test
    public void testEmptyFields() {

        boolean result = RegistrationService.register(
                "",
                "",
                "",
                "",
                "",
                "",
                "",
                ""
        );

        Assert.assertFalse(result);
    }
}