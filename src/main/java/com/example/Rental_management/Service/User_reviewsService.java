package com.example.Rental_management.Service;

import com.example.Rental_management.Entity.User_reviews;
import com.example.Rental_management.Repository.User_reviewsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class User_reviewsService {
    @Autowired
    User_reviewsRepository user_reviewsRepository;
    public User_reviews insert(User_reviews userReviews) {
        return user_reviewsRepository.save(userReviews);

    }
    public List<User_reviews> insertmany(List<User_reviews> userReviews) {
        return user_reviewsRepository.saveAll(userReviews);
    }

    public List<User_reviews> fetch() {
        return user_reviewsRepository.findAll();
    }

    public User_reviews fetchbyid(Integer reviewId) {
     return user_reviewsRepository.findById(reviewId).orElse(null);
    }

    public User_reviews update(Integer review_id, User_reviews userReviews)
    {
        User_reviews oldData = user_reviewsRepository.findById(review_id)
                .orElseThrow(() -> new RuntimeException("Review not found"));
        oldData.setRating(userReviews.getRating());
        oldData.setReview_comments(userReviews.getReview_comments());

        return user_reviewsRepository.save(oldData);
    }

    public String delete(Integer review_id)
    {
        User_reviews userReviews = user_reviewsRepository.findById(review_id)
                .orElseThrow(() -> new RuntimeException("Review not found"));

        user_reviewsRepository.delete(userReviews);

        return "Review deleted successfully";
    }



}
