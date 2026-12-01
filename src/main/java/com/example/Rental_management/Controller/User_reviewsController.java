package com.example.Rental_management.Controller;

import com.example.Rental_management.Entity.User_reviews;
import com.example.Rental_management.Service.User_reviewsService;
import jakarta.persistence.Entity;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@AllArgsConstructor
@NoArgsConstructor
@Data
@RestController
@RequestMapping("/User_reviews")
public class User_reviewsController {
    @Autowired
    User_reviewsService user_reviewsService;
    @PostMapping("/insert")
    public User_reviews insert(@RequestBody User_reviews userReviews) {
        return user_reviewsService.insert(userReviews);
    }

    @PostMapping("/insertmany")
    public List<User_reviews> insertmany(@RequestBody List<User_reviews> userReviews) {
        return user_reviewsService.insertmany(userReviews);
    }

    @GetMapping("/fetch")
    public List<User_reviews> fetch() {
        return user_reviewsService.fetch();
    }

    @GetMapping("/fetchall/{review_id}")
    public User_reviews fetchbyid(@PathVariable Integer review_id) {
        return user_reviewsService.fetchbyid(review_id);
    }

    @PutMapping("/update/{review_id}")
    public User_reviews update(
            @PathVariable Integer review_id,
            @RequestBody User_reviews userReviews) {
        return user_reviewsService.update(review_id, userReviews);
    }

    @DeleteMapping("/delete/{review_id}")
    public String delete(@PathVariable Integer review_id) {
        return user_reviewsService.delete(review_id);
    }
}
