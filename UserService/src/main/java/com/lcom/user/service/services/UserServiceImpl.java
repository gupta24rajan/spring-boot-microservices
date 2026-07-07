package com.lcom.user.service.services;

//import com.lcom.hotel.entities.Hotel;
//import com.lcom.hotel.services.HotelService;

import com.lcom.hotel.entities.Hotel;
import com.lcom.rating.Entities.Rating;
import com.lcom.user.service.entities.User;

import com.lcom.user.service.execption.ResourceNotFoundException;
import com.lcom.user.service.externalServices.HotelService;
import com.lcom.user.service.repository.UserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Arrays;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class UserServiceImpl  implements UserService {

    @Autowired
    private UserRepository userRepository;


    private Logger logger = LoggerFactory.getLogger(UserServiceImpl.class);

    @Autowired
    private RestTemplate restTemplate;

    @Autowired
    private HotelService hotelService;

    @Override
    public User saveUser(User user) {
        // generate unique userid
        String randomUserId = UUID.randomUUID().toString();
        user.setUserId(randomUserId);
        return userRepository.save(user);
    }

    @Override
    public List<User> getAllUser() {
        return userRepository.findAll();
    }

    @Override
    public User getUser(String userId) {
        // get user from database with the help of user repository
        User user= userRepository.findById(userId).orElseThrow(
                ()-> new ResourceNotFoundException("User with given id is Not Found on server!! :" + userId) );

        // fetch rating of the above from RATING SERVICE
        //http://localhost:8083/ratings/users/{userid}

        // 2. Dynamically Fetch all ratings for this user from RATING-SERVICE
        String ratingUrl = "http://RATING-SERVICE/ratings/users/" + user.getUserId();



        Rating[] ratingsArray = restTemplate.getForObject(ratingUrl, Rating[].class);

        // 3. Convert that typed array safely into a clean List<Rating>
        List<Rating> ratingsOfUser = Arrays.asList(ratingsArray);

        // 4. Loop through the properly cast Rating objects to fetch Hotel details
        List<Rating> ratingWithHotelList = ratingsOfUser.stream().map(rating -> {
              // Build the dynamic URL using the hotel name registered in Eureka
          //    String hotelUrl = "http://HOTEL-SERVICE/hotels/" + rating.getHotelId();

        // Make the network call to fetch hotel details
            // Fetch and map the Hotel details cleanly
      //  Hotel hotel = restTemplate.getForObject(hotelUrl, Hotel.class);


            Hotel hotel = hotelService.getHotel(rating.getHotelId());


        // Set the fetched hotel data into the current rating object
        rating.setHotel(hotel);

        return rating;
    }).collect(Collectors.toList());
      logger.info("Automatically fetched ratings for user {}: {}",user.getUserId(),ratingsOfUser);

        // 4. Attach the fully populated ratings list to your user object
      user.setRatings(ratingWithHotelList);
        return user;
    }

    @Override
    public User updateUser(User user, String userId) {

        User existingUser = userRepository.findById(userId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "User with given id not found : " + userId));

        existingUser.setName(user.getName());
        existingUser.setEmail(user.getEmail());
        existingUser.setAbout(user.getAbout());

        return userRepository.save(existingUser);
    }

    @Override
    public void deleteUser(String userId) {

        User user = userRepository.findById(userId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "User with given id not found : " + userId));

        userRepository.delete(user);
    }
}
