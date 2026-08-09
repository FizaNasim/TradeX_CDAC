package com.backend.entities;

import jakarta.persistence.AttributeOverride;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name = "stocks")
@AttributeOverride(name = "id", column = @Column(name = "stock_id"))
@Getter
@Setter
@NoArgsConstructor
@ToString

public class Stock extends BaseEntity {

    @Column(nullable = false)
    private String companyName;

    @Column(nullable = false, unique = true)
    private String symbol;

    @Column(nullable = false)
    private Double currentPrice;

    public Stock(String companyName, String symbol, Double currentPrice) {
        this.companyName = companyName;
        this.symbol = symbol;
        this.currentPrice = currentPrice;
    }
}