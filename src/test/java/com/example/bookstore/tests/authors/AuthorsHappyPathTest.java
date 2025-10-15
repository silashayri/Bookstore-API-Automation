package com.example.bookstore.tests.authors;

import com.example.bookstore.core.BaseTest;
import com.example.bookstore.core.ExtentReportExtension;
import com.example.bookstore.clients.AuthorsClient;
import com.example.bookstore.clients.BooksClient;
import com.example.bookstore.models.Author;
import com.example.bookstore.models.Book;
import com.example.bookstore.utils.DataFactory;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import static org.hamcrest.Matchers.*;

@ExtendWith(ExtentReportExtension.class)
public class AuthorsHappyPathTest extends BaseTest {

    @Test
    @Tag("smoke")
    void getAllAuthors_shouldReturn200AndNonEmpty() {
        AuthorsClient.getAuthors().then().statusCode(200).body("size()", greaterThan(0));
    }

    @Test
    void createAndUpdateAuthor_shouldSucceed() {
        Book book = DataFactory.randomBook();
        int bookId = BooksClient.createBook(book)
                .then().statusCode(anyOf(is(200), is(201)))
                .extract().jsonPath().getInt("id");

        Author author = DataFactory.randomAuthor(bookId);
        int authorId = AuthorsClient.createAuthor(author)
                .then().statusCode(anyOf(is(200), is(201)))
                .extract().jsonPath().getInt("id");

        AuthorsClient.getAuthorById(authorId)
                .then().statusCode(200)
                .body("firstName", equalTo(author.getFirstName()));

        author.setFirstName(author.getFirstName() + " Updated");
        AuthorsClient.updateAuthor(authorId, author)
                .then().statusCode(anyOf(is(200), is(204)));

        AuthorsClient.getAuthorById(authorId)
                .then().statusCode(200)
                .body("firstName", equalTo(author.getFirstName()));
    }

    @Test
    void getAuthorById_shouldReturn200AndExpectedFields() {
        int existingAuthorId = AuthorsClient.getAuthors()
                .then().statusCode(200)
                .extract().jsonPath().getInt("[0].id");

        AuthorsClient.getAuthorById(existingAuthorId)
                .then().statusCode(200)
                .body("id", is(existingAuthorId))
                .body("firstName", not(isEmptyOrNullString()))
                .body("lastName", not(isEmptyOrNullString()));
    }
}


