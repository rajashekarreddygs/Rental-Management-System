package com.example.Rental_management.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor

public class User_reviews {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="review_id")
    private Integer review_id;
    @ManyToOne
    @JoinColumn(name="rental_id")
    private Integer rental_id;
    @ManyToOne
    @JoinColumn(name="reviewer_user_id")
    private Integer reviewer_user_id;
    @ManyToOne
    @JoinColumn(name="reviewed_user_id")
    private Integer reviewed_user_id;
    @Column(name="rating")
    private Integer rating;
    @Column(name="review_comments")
    private String review_comments;

}
