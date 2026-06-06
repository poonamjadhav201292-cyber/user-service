package com.user.UserService.external.services;

import com.user.UserService.entities.Rating;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;

@FeignClient(name = "RATINGSERVICE")
public interface RatingService {

    @PostMapping("/rating")
    public Rating createRating(Rating values);
}
