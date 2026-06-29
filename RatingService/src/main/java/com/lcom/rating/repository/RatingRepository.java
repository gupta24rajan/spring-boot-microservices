package com.lcom.rating.repository;

import com.lcom.rating.Entities.Rating;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RatingRepository extends JpaRepository<Rating, Integer> {

    // custom finder methods
    List<Rating>findByHotelId(String hotelId);
    List<Rating> findByUserId(String hotelId);
}
