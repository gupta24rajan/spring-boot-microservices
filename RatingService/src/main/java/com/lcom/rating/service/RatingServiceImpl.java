package com.lcom.rating.service;

import com.lcom.rating.Entities.Rating;
import com.lcom.rating.repository.RatingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class RatingServiceImpl implements RatingService {

    @Autowired
    private RatingRepository ratingRepository;

    @Override
    public Rating create(Rating rating) {
        rating.setRatingId(UUID.randomUUID().toString());
        // Save rating into database
        return ratingRepository.save(rating);
    }

    @Override
    public List<Rating> getRatings() {

        // Return all ratings
        return ratingRepository.findAll();
    }

    @Override
    public List<Rating> getRatingByUserId(String userId) {

        // Return ratings of a specific user
        return ratingRepository.findByUserId(userId);
    }

    @Override
    public List<Rating> getRatingByHotelId(String hotelId) {

        // Return ratings of a specific hotel
        return ratingRepository.findByHotelId(hotelId);
    }
}