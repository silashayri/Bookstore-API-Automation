package com.example.bookstore.clients;

import com.example.bookstore.core.RestClient;
import com.example.bookstore.models.Author;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public final class AuthorsClient {
    private AuthorsClient() { }

    public static Response getAuthors() {
        return given().spec(RestClient.requestSpec())
                .when().get("/api/v1/Authors");
    }

    public static Response getAuthorById(int id) {
        return given().spec(RestClient.requestSpec())
                .when().get("/api/v1/Authors/{id}", id);
    }

    public static Response createAuthor(Author author) {
        return given().spec(RestClient.requestSpec())
                .body(author)
                .when().post("/api/v1/Authors");
    }

    public static Response updateAuthor(int id, Author author) {
        return given().spec(RestClient.requestSpec())
                .body(author)
                .when().put("/api/v1/Authors/{id}", id);
    }
}


