package com.lcom.user.service.externalServices;

import com.lcom.rating.Entities.Rating;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;


@FeignClient(name="RATING-SERVICE")
public interface RatingService {

    // get


    // Post

    @PostMapping("/ratings")
    Rating createRating(Rating rating);

    //put
   @PutMapping("/ratings/{ratingId}")
     Rating updateRating(@PathVariable ("ratingId") String ratingId, Rating rating);

   // delete
    @DeleteMapping("/ratings/{ratingId}")
    void deleteRating(@PathVariable ("ratingId") String ratingId);
}
