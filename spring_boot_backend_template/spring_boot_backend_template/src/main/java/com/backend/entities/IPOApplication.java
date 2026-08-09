package com.backend.entities;

import java.time.LocalDateTime;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name = "ipo_applications")
@AttributeOverride(name = "id",
column = @Column(name = "application_id"))
@Getter
@Setter
@NoArgsConstructor
@ToString

public class IPOApplication extends BaseEntity {

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    @ManyToOne
    @JoinColumn(name = "ipo_id")
    private IPO ipo;

    private Integer lots;
    @Column(nullable = false)
    private Double amount;


    @Enumerated(EnumType.STRING)
    private IPOApplicationStatus status;

    private LocalDateTime appliedDate;
   
    public IPOApplication(User user,
            IPO ipo,
            Integer lots,
            Double amount,
            IPOApplicationStatus status) {

this.user = user;
this.ipo = ipo;
this.lots = lots;
this.amount = amount;
this.status = status;
this.appliedDate = LocalDateTime.now();
}
}