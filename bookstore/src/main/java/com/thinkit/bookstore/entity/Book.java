package com.thinkit.bookstore.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "BOOKS")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Book {
    @Id
    @Column(name = "BOOK_ID")
    private Long bookId;

    private String title;
    private String author;
    private String publisher;
    private String isbn;

    private Double price;

    @Column(name = "BOOK_STATUS", nullable = false)
    private String bookStatus; // FOR_SALE, SOLD, RENTED

    @ManyToOne
    @JoinColumn(name = "BOOKSHELF_ID")
    private Bookshelf bookshelfId;

    @ManyToOne
    @JoinColumn(name = "SELLER_ID")
    private User sellerId;

    @Column(name = "CREATED_AT")
    private java.time.LocalDateTime createdAt;
}
