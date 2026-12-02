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
    @Column(name="complaint_id")
    private Integer complaint_id;

    @ManyToOne
    @JoinColumn(name="rental_id")
    private Rental_details rental_id;

    @ManyToOne
    @JoinColumn(name="complaining_user_id")
    private User complaining_user_id;

    @ManyToOne
    @JoinColumn(name="reported_user_id")
    private User reported_user_id;

    @Column(name="complaint_type")
    private String complaint_type;

    @Column(name="complaint_description")
    private String complaint_description;
    
    @Column(name="complaint_status")
    private String complaint_status;
}
