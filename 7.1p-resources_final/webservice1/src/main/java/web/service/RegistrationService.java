package web.service;

public class RegistrationService {

    public static boolean register(String firstName,
                                   String lastName,
                                   String email,
                                   String username,
                                   String password,
                                   String confirmPassword,
                                   String dob,
                                   String phone) {

        if (isEmpty(firstName) ||
            isEmpty(lastName) ||
            isEmpty(email) ||
            isEmpty(username) ||
            isEmpty(password) ||
            isEmpty(confirmPassword) ||
            isEmpty(dob) ||
            isEmpty(phone)) {
            return false;
        }

        if (!email.contains("@") || !email.contains(".")) {
            return false;
        }

        if (password.length() < 6) {
            return false;
        }

        if (!password.equals(confirmPassword)) {
            return false;
        }

        if (!phone.matches("[0-9]{10}")) {
            return false;
        }

        if (!dob.matches("[0-9]{4}-[0-9]{2}-[0-9]{2}")) {
            return false;
        }

        return true;
    }

    private static boolean isEmpty(String value) {
        return value == null || value.trim().isEmpty();
    }
}