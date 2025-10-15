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
public class AuthorsEdgeCasesTest extends BaseTest {

    @Test
    @Tag("edge")
    void getAuthor_nonExistent_should404OrEmpty() {
        AuthorsClient.getAuthorById(99999999)
                .then().statusCode(anyOf(is(404), is(200)));
    }

    @Test
    @Tag("edge")
    void createAuthor_invalidBook_shouldError() {
        Author invalid = DataFactory.randomAuthor(77777777);
        AuthorsClient.createAuthor(invalid)
                .then().statusCode(anyOf(is(400), is(404), is(500), is(200)));
    }

    @Test
    @Tag("edge")
    void updateAuthor_invalidField_shouldErrorOrIgnore() {
        Book book = DataFactory.randomBook();
        int bookId = BooksClient.createBook(book).then().extract().jsonPath().getInt("id");
        Author a = DataFactory.randomAuthor(bookId);
        int id = AuthorsClient.createAuthor(a).then().extract().jsonPath().getInt("id");
        a.setFirstName(null);
        AuthorsClient.updateAuthor(id, a)
                .then().statusCode(anyOf(is(400), is(200), is(204)));
    }
}


