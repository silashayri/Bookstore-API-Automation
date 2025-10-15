package com.example.bookstore.clients;

import com.example.bookstore.core.RestClient;
import com.example.bookstore.models.Book;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public final class BooksClient {
    private BooksClient() { }

    public static Response getBooks() {
        return given().spec(RestClient.requestSpec())
                .when().get("/api/v1/Books");
    }

    public static Response getBookById(int id) {
        return given().spec(RestClient.requestSpec())
                .when().get("/api/v1/Books/{id}", id);
    }

    public static Response createBook(Book book) {
        return given().spec(RestClient.requestSpec())
                .body(book)
                .when().post("/api/v1/Books");
    }

    public static Response updateBook(int id, Book book) {
        return given().spec(RestClient.requestSpec())
                .body(book)
                .when().put("/api/v1/Books/{id}", id);
    }

    public static Response deleteBook(int id) {
        return given().spec(RestClient.requestSpec())
                .when().delete("/api/v1/Books/{id}", id);
    }
}


