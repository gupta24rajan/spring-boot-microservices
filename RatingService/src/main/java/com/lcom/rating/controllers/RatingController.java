package com.lcom.rating.controllers;

import com.lcom.rating.Entities.Rating;
import com.lcom.rating.service.RatingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/ratings")
public class RatingController {

    @Autowired
    private RatingService ratingService;

    // Create Rating
    @PostMapping
    public ResponseEntity<Rating> createRating(@RequestBody Rating rating) {

        Rating savedRating = ratingService.create(rating);

        return new ResponseEntity<>(savedRating, HttpStatus.CREATED);
    }

    // Get All Ratings
    @GetMapping
    public ResponseEntity<List<Rating>> getRatings() {

        List<Rating> ratings = ratingService.getRatings();

        return ResponseEntity.ok(ratings);
    }

    // Get Ratings By User Id
    @GetMapping("/users/{userId}")
    public ResponseEntity<List<Rating>> getRatingsByUserId(
            @PathVariable String userId) {

        List<Rating> ratings = ratingService.getRatingByUserId(userId);

        return ResponseEntity.ok(ratings);
    }

    // Get Ratings By Hotel Id
    @GetMapping("/hotels/{hotelId}")
    public ResponseEntity<List<Rating>> getRatingsByHotelId(
            @PathVariable String hotelId) {

        List<Rating> ratings = ratingService.getRatingByHotelId(hotelId);

        return ResponseEntity.ok(ratings);
    }
}
