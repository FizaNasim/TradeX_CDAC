package com.backend.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name = "portfolio")
@AttributeOverride(name = "id",
column = @Column(name = "portfolio_id"))
@Getter
@Setter
@NoArgsConstructor
@ToString

public class Portfolio extends BaseEntity {

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    @ManyToOne
    @JoinColumn(name = "stock_id")
    private Stock stock;

    private Integer quantity;

    private Double buyPrice;

    public Portfolio(User user, Stock stock, Integer quantity, Double buyPrice) {
        this.user = user;
        this.stock = stock;
        this.quantity = quantity;
        this.buyPrice = buyPrice;
    }
}