package com.backend.entities;

import java.time.LocalDateTime;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name = "trades")
@AttributeOverride(name = "id",
column = @Column(name = "trade_id"))
@Getter
@Setter
@NoArgsConstructor
@ToString

public class Trade extends BaseEntity {

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    @ManyToOne
    @JoinColumn(name = "stock_id")
    private Stock stock;

    @Enumerated(EnumType.STRING)
    private TradeType tradeType;

    private Integer quantity;

    private Double price;

    private LocalDateTime tradeDate;

    public Trade(User user, Stock stock, TradeType tradeType,
            Integer quantity, Double price,
            LocalDateTime tradeDate) {

        this.user = user;
        this.stock = stock;
        this.tradeType = tradeType;
        this.quantity = quantity;
        this.price = price;
        this.tradeDate = tradeDate;
    }
}