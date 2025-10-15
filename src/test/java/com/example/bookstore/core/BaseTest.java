package com.example.bookstore.core;

import io.restassured.RestAssured;
import org.junit.jupiter.api.BeforeAll;

public abstract class BaseTest {
    @BeforeAll
    static void baseSetup() {
        RestAssured.requestSpecification = RestClient.requestSpec();
        RestAssured.enableLoggingOfRequestAndResponseIfValidationFails();
    }
}


