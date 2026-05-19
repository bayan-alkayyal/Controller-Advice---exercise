package com.example.Home.Service.System.Controller;

import com.example.Home.Service.System.Api.ApiResponse;
import com.example.Home.Service.System.Model.Provider;
import com.example.Home.Service.System.Model.Review;
import com.example.Home.Service.System.Service.ReviewService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/review")
@RequiredArgsConstructor
public class ReviewController {

    private final ReviewService reviewService ;

    @GetMapping("/get")
    public ResponseEntity<?> getReviews(){
        return ResponseEntity.status(200).body(reviewService.getReviews());
    }


    @PostMapping("/add")
    public ResponseEntity<?> addReview(@RequestBody @Valid Review review){

        reviewService.addReview(review);
        return ResponseEntity.status(200).body(new ApiResponse("Review added successfully"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateReview(@PathVariable Integer id , @RequestBody @Valid Review review){

        reviewService.updateReview(id, review);
        return ResponseEntity.status(200).body(new ApiResponse("Review updated successfully"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteReview(@PathVariable Integer id){

        reviewService.deleteReview(id);
        return ResponseEntity.status(200).body(new ApiResponse("Review deleted successfully"));
    }

    @GetMapping("booking-review/{bookingId}")
    public ResponseEntity<?> getBookingReview(@PathVariable Integer bookingId){
        return ResponseEntity.status(200).body(reviewService.getBookingReview(bookingId));
    }

    @PutMapping("/like/{reviewId}")
    public ResponseEntity<?> likeReview(@PathVariable Integer reviewId) {

        reviewService.likeReview(reviewId);
        return ResponseEntity.status(200).body(new ApiResponse("Review liked successfully"));
    }

    @GetMapping("/get-all-review/{providerId}")
    public ResponseEntity<?> getAllProviderReviews(@PathVariable Integer providerId){

        List<Review> reviews = reviewService.getAllProviderReviews(providerId);
        return ResponseEntity.status(200).body(reviews);
    }

    @GetMapping("/average-rating/{providerId}")
    public ResponseEntity<?> getAverageRating(@PathVariable Integer providerId){

        double avg = reviewService.getProviderAverageRating(providerId);
        return ResponseEntity.status(200).body(avg);
    }

}
