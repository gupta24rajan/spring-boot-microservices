package com.lcom.rating.Entities;

import com.lcom.hotel.entities.Hotel;
import jakarta.persistence.*;
import lombok.*;


@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
@Table(name ="user_rating")
public class Rating {

    @Id
    private String ratingId;
    private  String userId;
    private String hotelId;
    private int rating;
    private String feedback;

    @Transient
    @ManyToOne
    @JoinColumn(name = "hotel_id")
    private Hotel hotel;
}
