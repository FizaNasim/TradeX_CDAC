package com.backend.entities;

import java.time.LocalDate;

import jakarta.persistence.AttributeOverride;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name = "ipos")
@AttributeOverride(name = "id",
        column = @Column(name = "ipo_id"))
@Getter
@Setter
@NoArgsConstructor
@ToString
public class IPO extends BaseEntity {

    @Column(nullable = false)
    private String companyName;

    @Column(nullable = false)
    private Double priceBand;

    @Column(nullable = false)
    private LocalDate openDate;

    @Column(nullable = false)
    private LocalDate closeDate;

    public IPO(String companyName,
               Double priceBand,
               LocalDate openDate,
               LocalDate closeDate) {

        this.companyName = companyName;
        this.priceBand = priceBand;
        this.openDate = openDate;
        this.closeDate = closeDate;
    }

    // IPO open hai ya nahi
    public boolean isOpen() {

        LocalDate today = LocalDate.now();

        return !today.isBefore(openDate)
                && !today.isAfter(closeDate);
    }
}