package com.thinkit.bookstore.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "ORDERS")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Order {
    @Id
    @Column(name = "ORDER_ID")
    private Long orderId;

    @ManyToOne
    @JoinColumn(name = "USER_ID")
    private User userId;

    @ManyToOne
    @JoinColumn(name = "BOOK_ID")
    private Book bookId;

    @Column(name = "ORDER_TYPE", nullable = false)
    private String orderType; // PURCHASE, RENTAL

    private Double amount;

    @Column(name = "ORDER_DATE")
    private java.time.LocalDateTime orderDate;

    @Column(name = "ORDER_STATUS")
    private String orderStatus;
}
