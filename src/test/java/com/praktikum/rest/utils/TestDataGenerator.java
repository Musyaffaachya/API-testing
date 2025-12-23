package com.praktikum.rest.utils;

import com.github.javafaker.Faker;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

public class TestDataGenerator {
    private static final Faker faker = new Faker(new Locale("id-ID"));

    public static Map<String, Object> generateUserData() {
        Map<String, Object> userData = new HashMap<>();
        userData.put("name", faker.name().fullName());
        userData.put("username", faker.name().username().replaceAll("[^a-zA-Z0-9]", ""));
        userData.put("email", faker.internet().emailAddress());
        userData.put("phone", faker.phoneNumber().phoneNumber());
        userData.put("website", faker.internet().url());

        Map<String, Object> address = new HashMap<>();
        address.put("street", faker.address().streetAddress());
        address.put("city", faker.address().city());
        address.put("zipcode", faker.address().zipCode());
        userData.put("address", address);

        Map<String, Object> company = new HashMap<>();
        company.put("name", faker.company().name());
        company.put("catchPhrase", faker.company().catchPhrase());
        userData.put("company", company);

        return userData;
    }

    public static Map<String, Object> generateCompanyData() {
        Map<String, Object> companyData = new HashMap<>();
        companyData.put("name", faker.company().name());
        companyData.put("catchPhrase", faker.company().catchPhrase());
        companyData.put("bs", faker.company().bs());
        return companyData;
    }

    public static Map<String, Object> generateUserWithAddress() {
        Map<String, Object> userData = generateUserData();
        Map<String, Object> address = new HashMap<>();
        address.put("street", faker.address().streetAddress());
        address.put("city", faker.address().city());
        address.put("zipcode", faker.address().zipCode());
        userData.put("address", address);
        return userData;
    }

    public static Map<String, Object> generateLoginData() {
        Map<String, Object> loginData = new HashMap<>();
        loginData.put("email", faker.internet().emailAddress());
        loginData.put("password", faker.internet().password(8, 12, true, true, true));
        return loginData;
    }

    public static String generateUserJson() {
        return String.format("""
        {
            "name": "%s",
                "username": "%s",
                "email": "%s"
        }
        """,
                faker.name().fullName(),
                faker.name().username().replaceAll("[^a-zA-Z0-9]", ""),
                faker.internet().emailAddress());
    }

    public static Map<String, Object> generateValidUserData() {
        Map<String, Object> userData = new HashMap<>();
        userData.put("name", "Test User " + faker.number().digits(3));
        userData.put("username", "user" + faker.number().digits(3));
        userData.put("email", faker.internet().emailAddress());
        return userData;
    }

    public static Map<String, Object> generateProductData() {
        Map<String, Object> productData = new HashMap<>();
        productData.put("name", faker.commerce().productName());
        productData.put("price", faker.commerce().price());
        productData.put("department", faker.commerce().department());
        productData.put("material", faker.commerce().material());
        return productData;
    }

    @SuppressWarnings("unchecked")
    public static Map<String, Object>[] generateMultipleUsers(int count) {
        Map<String, Object>[] users = new HashMap[count];
        for (int i = 0; i < count; i++) {
            users[i] = generateUserData();
        }
        return users;
    }
}