package utils;

import com.github.javafaker.Faker;
import com.aventstack.extentreports.Status;
import extentreports.ExtentTestManager;

public class FakerUtils {

    private static final Faker faker = new Faker();

    public static String getNarration(int words) {
        String narration = faker.lorem().sentence();
        ExtentTestManager.getTest().log(Status.INFO,
                "Generated Narration: " + narration);
        return narration;
    }






    public static String getUniqueNarration() {
        String narration = faker.lorem().sentence() + " "
                + System.currentTimeMillis();
        ExtentTestManager.getTest().log(Status.INFO,
                "Generated Unique Narration: " + narration);
        return narration;
    }

    public static String getFullName() {
        String name = faker.name().fullName();
        ExtentTestManager.getTest().log(Status.INFO,
                "Generated Name: " + name);
        return name;
    }

    public static String getEmail() {
        String email = faker.internet().emailAddress();
        ExtentTestManager.getTest().log(Status.INFO,
                "Generated Email: " + email);
        return email;
    }

    public static String getPhoneNumber() {
        String phone = faker.phoneNumber().cellPhone();
        ExtentTestManager.getTest().log(Status.INFO,
                "Generated Phone Number: " + phone);
        return phone;
    }

    public static String getAddress() {
        String address = faker.address().fullAddress();
        ExtentTestManager.getTest().log(Status.INFO,
                "Generated Address: " + address);
        return address;
    }

    public static String getCompanyName() {
        String company = faker.company().name();
        ExtentTestManager.getTest().log(Status.INFO,
                "Generated Company Name: " + company);
        return company;
    }

    public static String getNumericData(int digits) {
        String number = faker.number().digits(digits);
        ExtentTestManager.getTest().log(Status.INFO,
                "Generated Numeric Data: " + number);
        return number;
    }

    public static String getAlphaNumeric(int length) {
        String value = faker.lorem().characters(length, true, true);
        ExtentTestManager.getTest().log(Status.INFO,
                "Generated AlphaNumeric Value: " + value);
        return value;
    }
}
