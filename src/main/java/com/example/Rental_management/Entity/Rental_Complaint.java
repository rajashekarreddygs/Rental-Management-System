package com.example.Rental_management.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor

public class Rental_Complaint {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="complaint_id")
    private Integer complaint_id;
    @ManyToOne
    @JoinColumn(name="rental_id")
    private Integer rental_id;
    @ManyToOne
    @Column(name="complaining_user_id")
    private Integer complaining_user_id;
    @ManyToOne
    @Column(name="reported_user_id")
    private Integer reported_user_id;
    @Column(name="complaint_type")
    private String complaint_type;
    @Column(name="complaint_description")
    private String complaint_description;
    @Column(name="complaint_status")
    private String complaint_status;
}
