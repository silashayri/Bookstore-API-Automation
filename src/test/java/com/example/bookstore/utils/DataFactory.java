package com.example.bookstore.utils;

import com.github.javafaker.Faker;
import com.example.bookstore.models.Book;
import com.example.bookstore.models.Author;

import java.time.OffsetDateTime;
import java.time.format.DateTimeFormatter;
import java.util.concurrent.ThreadLocalRandom;

public final class DataFactory {
    private static final Faker FAKER = new Faker();

    private DataFactory() { }

    public static Book randomBook() {
        Book b = new Book();
        b.setId(ThreadLocalRandom.current().nextInt(100000, 999999));
        b.setTitle(FAKER.book().title());
        b.setDescription(FAKER.lorem().sentence());
        b.setPageCount(ThreadLocalRandom.current().nextInt(50, 1000));
        b.setExcerpt(FAKER.lorem().paragraph());
        b.setPublishDate(DateTimeFormatter.ISO_OFFSET_DATE_TIME.format(OffsetDateTime.now()));
        return b;
    }

    public static Book invalidBookMissingTitle() {
        Book b = randomBook();
        b.setTitle(null);
        return b;
    }

    public static Author randomAuthor(int idBook) {
        Author a = new Author();
        a.setId(ThreadLocalRandom.current().nextInt(100000, 999999));
        a.setIdBook(idBook);
        a.setFirstName(FAKER.name().firstName());
        a.setLastName(FAKER.name().lastName());
        return a;
    }
}


