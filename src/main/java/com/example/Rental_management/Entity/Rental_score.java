package com.example.Rental_management.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
@Table(name = "Rental_score")
public class Rental_score {

    @Id
    @Column(name = "score_id")
    private Integer score_id;

    @ManyToOne
    @JoinColumn(name = "rental_id")
    private Rental_details rental_id;

    @Column(name = "owner_rental_score")
    private BigDecimal owner_rental_score;

    @Column(name = "rental_rental_score")
    private BigDecimal rental_rental_score;

    @Column(name = "owner_trust_score")
    private BigDecimal owner_trust_score;

    @Column(name = "rental_trust_score")
    private BigDecimal rental_trust_score;

    @Column(name = "local_date")
    private LocalDateTime local_date;
}