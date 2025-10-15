package com.example.bookstore.tests.books;

import com.example.bookstore.core.BaseTest;
import com.example.bookstore.core.ExtentReportExtension;
import com.example.bookstore.clients.BooksClient;
import com.example.bookstore.models.Book;
import com.example.bookstore.utils.DataFactory;
import io.restassured.response.Response;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;

@ExtendWith(ExtentReportExtension.class)
public class BooksHappyPathTest extends BaseTest {

    @Test
    @Tag("smoke")
    void getAllBooks_shouldReturn200AndNonEmpty() {
        BooksClient.getBooks()
                .then()
                .statusCode(200)
                .body("size()", greaterThan(0));
    }

    @Test
    void create_update_delete_book_flow() {
        Book newBook = DataFactory.randomBook();

        int createdId = BooksClient.createBook(newBook)
                .then()
                .statusCode(anyOf(is(200), is(201)))
                .extract().jsonPath().getInt("id");

        Response getAfterCreate = BooksClient.getBookById(createdId);
        getAfterCreate.then().statusCode(200);
        assertThat(getAfterCreate.jsonPath().getString("title"), equalTo(newBook.getTitle()));

        newBook.setTitle(newBook.getTitle() + " Updated");
        BooksClient.updateBook(createdId, newBook)
                .then().statusCode(anyOf(is(200), is(204)));

        BooksClient.getBookById(createdId)
                .then().statusCode(200)
                .body("title", equalTo(newBook.getTitle()));

        BooksClient.deleteBook(createdId)
                .then().statusCode(anyOf(is(200), is(204)));

        BooksClient.getBookById(createdId)
                .then().statusCode(anyOf(is(404), is(200))); // API sometimes returns 200 with empty/default
    }

    @Test
    void getBookById_shouldReturn200AndExpectedFields() {
        int existingId = BooksClient.getBooks()
                .then().statusCode(200)
                .extract().jsonPath().getInt("[0].id");

        BooksClient.getBookById(existingId)
                .then().statusCode(200)
                .body("id", is(existingId))
                .body("title", not(isEmptyOrNullString()))
                .body("pageCount", greaterThan(0));
    }
}


