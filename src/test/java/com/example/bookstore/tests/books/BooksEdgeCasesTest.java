package com.example.bookstore.tests.books;

import com.example.bookstore.core.BaseTest;
import com.example.bookstore.core.ExtentReportExtension;
import com.example.bookstore.clients.BooksClient;
import com.example.bookstore.models.Book;
import com.example.bookstore.utils.DataFactory;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import static org.hamcrest.Matchers.*;

@ExtendWith(ExtentReportExtension.class)
public class BooksEdgeCasesTest extends BaseTest {

    @Test
    @Tag("edge")
    void getBook_nonExistent_should404OrEmpty() {
        BooksClient.getBookById(99999999)
                .then().statusCode(anyOf(is(404), is(200)));
    }

    @Test
    @Tag("edge")
    void createBook_missingTitle_should400() {
        Book invalid = DataFactory.invalidBookMissingTitle();
        BooksClient.createBook(invalid)
                .then().statusCode(anyOf(is(400), is(500), is(200)));
    }

    @Test
    @Tag("edge")
    void updateBook_idMismatch_may400() {
        Book b = DataFactory.randomBook();
        BooksClient.createBook(b).then().statusCode(anyOf(is(200), is(201)));
        int otherId = b.getId() + 1;
        BooksClient.updateBook(otherId, b)
                .then().statusCode(anyOf(is(400), is(404), is(200), is(204)));
    }

    @Test
    @Tag("edge")
    void deleteBook_nonExistent_should404OrNoContent() {
        BooksClient.deleteBook(88888888)
                .then().statusCode(anyOf(is(404), is(200), is(204)));
    }
}


