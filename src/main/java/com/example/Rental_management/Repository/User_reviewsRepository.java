package com.example.Rental_management.Repository;

import com.example.Rental_management.Entity.User_reviews;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.RestController;

@Repository
public interface User_reviewsRepository  extends JpaRepository<User_reviews,Integer> {
}
