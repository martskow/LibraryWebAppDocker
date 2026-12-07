package com.example.technologiesieciowe;

import com.example.technologiesieciowe.commonTypes.UserRole;
import com.example.technologiesieciowe.infrastructure.entity.UserEntity;
import com.example.technologiesieciowe.infrastructure.entity.BookEntity;
import com.example.technologiesieciowe.infrastructure.repository.UserRepository;
import com.example.technologiesieciowe.infrastructure.repository.BookRepository;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initializeDatabase(
            UserRepository userRepository,
            BookRepository bookRepository,
            PasswordEncoder passwordEncoder,
            @Value("${app.initial-librarian.username}") String username,
            @Value("${app.initial-librarian.password}") String password,
            @Value("${app.initial-librarian.email}") String email
    ) {
        return args -> {

            //initial librarian
            if (userRepository.getByUserName(username) == null) {

                if (userRepository.getByEmail(email) != null) {
                    throw new IllegalStateException(
                            "Initial librarian email is already used."
                    );
                }

                UserEntity librarian = new UserEntity();
                librarian.setUserName(username);
                librarian.setUserPassword(passwordEncoder.encode(password));
                librarian.setRole(UserRole.ROLE_LIBRARIAN);
                librarian.setEmail(email);
                librarian.setUserFirstName("Initial");
                librarian.setUserLastName("Librarian");

                userRepository.save(librarian);

                System.out.println("Initial librarian created.");
            } else {
                System.out.println("Initial librarian already exists.");
            }

            //sample books
            addBookIfNotExists(
                    bookRepository,
                    "9780747532699",
                    "Harry Potter i Kamień Filozoficzny",
                    "J.K. Rowling",
                    "Bloomsbury",
                    "1997",
                    5
            );

            addBookIfNotExists(
                    bookRepository,
                    "9780000000002",
                    "Podręcznik programowania",
                    "Jan Kowalski",
                    "Demo Publishing",
                    "2024",
                    3
            );

            addBookIfNotExists(
                    bookRepository,
                    "9780000000019",
                    "Lalka",
                    "Bolesław Prus",
                    "Gebethner i Wolff",
                    "1890",
                    4
            );

            System.out.println("Database initialization completed.");
        };
    }

    private void addBookIfNotExists(
            BookRepository bookRepository,
            String isbn,
            String title,
            String author,
            String publisher,
            String publishYear,
            Integer availableCopies
    ) {

        if (bookRepository.getByIsbn(isbn) != null) {
            System.out.println("Book already exists: " + title);
            return;
        }

        BookEntity book = new BookEntity();

        book.setIsbn(isbn);
        book.setTitle(title);
        book.setAuthor(author);
        book.setPublisher(publisher);
        book.setPublishYear(publishYear);
        book.setAvailableCopies(availableCopies);

        bookRepository.save(book);

        System.out.println("Added sample book: " + title);
    }
}
