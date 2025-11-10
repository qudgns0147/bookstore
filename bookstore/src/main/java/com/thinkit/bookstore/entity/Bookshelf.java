package com.thinkit.bookstore.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "BOOKSHELVES")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Bookshelf {
    @Id
    @Column(name = "BOOKSHELVES_ID")
    private Long bookshelvesId;

    @Column(name = "SHELF_SIZE")
    private String shelfSize; // SMALL, MEDIUM, LARGE

    private String location;

    @Column(name = "RENTAL_PRICE")
    private Double rentalPrice;

    @Column(name = "SHELF_STATUS", nullable = false)
    private String shelfStatus; // AVAILABLE, RENTED

    @ManyToOne
    @JoinColumn(name = "SELLER_ID")
    private User sellerId;

    @Column(name = "CREATED_AT")
    private java.time.LocalDateTime createdAt;

    private Integer period;
}
