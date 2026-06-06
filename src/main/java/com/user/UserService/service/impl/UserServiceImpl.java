package com.user.UserService.service.impl;

import com.user.UserService.entities.Hotel;
import com.user.UserService.entities.Rating;
import com.user.UserService.entities.User;
import com.user.UserService.exception.ResourceNotFoundException;
import com.user.UserService.external.services.HotelService;
import com.user.UserService.repository.UserRepository;
import com.user.UserService.service.UserService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RestTemplate restTemplate;

    @Autowired
    private HotelService hotelService;

//    @Autowired
//    private Logger logger= LoggerFactory.getLogger(UserServiceImpl.class);

    @Override
    public User saveUser(User user) {
        String randomId=UUID.randomUUID().toString();
        user.setUserid(randomId);
        return userRepository.save(user);
    }

    @Override
    public List<User> getAlluser() {
        return userRepository.findAll();
    }

    @Override
    public User getUser(String userid) {
        //http://localhost:8083/rating/users/5715f9c0-4276-4e08-9fa1-dc340a8da395

        User user = userRepository.findById(userid).orElseThrow(()->new ResourceNotFoundException("user with given id is not found on server---"+userid));
        Rating[] ratingOfUser = restTemplate.getForObject("http://RATINGSERVICE/rating/users/"+user.getUserid()
                , Rating[].class);
        assert ratingOfUser != null;
        List<Rating>ratingList =Arrays.stream(ratingOfUser).peek(rating -> {
           //ResponseEntity<Hotel> hotel=restTemplate.getForEntity("http://HOTELSERVICE/hotels/"+rating.getHotelId(), Hotel.class);
           Hotel hotel1=hotelService.getHotel(rating.getHotelId());
            rating.setHotel(hotel1);
        }).toList();
        user.setRatings(ratingList);
        return user;
    }
}

