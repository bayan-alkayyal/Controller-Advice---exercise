package com.example.Home.Service.System.Service;

import com.example.Home.Service.System.Api.ApiException;
import com.example.Home.Service.System.Model.Booking;
import com.example.Home.Service.System.Model.Customer;
import com.example.Home.Service.System.Model.Provider;
import com.example.Home.Service.System.Model.Review;
import com.example.Home.Service.System.Repository.BookingRepository;
import com.example.Home.Service.System.Repository.CustomerRepository;
import com.example.Home.Service.System.Repository.ProviderRepository;
import com.example.Home.Service.System.Repository.ReviewRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ReviewService {

    private final ReviewRepository reviewRepository ;
    private final BookingRepository bookingRepository ;
    private final CustomerRepository customerRepository;
    private final ProviderRepository providerRepository;

    public List<Review> getReviews(){
        return reviewRepository.findAll();
    }

    public void addReview(Review review) {
        Booking booking = bookingRepository.findBookingById(review.getBookingId());

        if (booking == null) {
            throw new ApiException("Booking not found");
        }

        if(!booking.getStatus().equals("COMPLETED")){
            throw new ApiException("Only completed booking can be reviewed");
        }

        Review existingReview = reviewRepository.findReviewByBookingId(review.getBookingId());

        if(existingReview != null){
            throw new ApiException("Booking already reviewed");
        }

        Customer customer = customerRepository.findCustomerById(booking.getCustomerId());

        if(customer == null){
            throw new ApiException("Customer not found");
        }

        Provider provider = providerRepository.findProviderById(booking.getProviderId());

        if(provider == null){
            throw new ApiException("Provider not found");
        }

        review.setCustomerId(booking.getCustomerId());
        review.setProviderId(booking.getProviderId());
        review.setLikes(0);

        reviewRepository.save(review);
    }



    public void updateReview(Integer id , Review review){

        Review oldReview = reviewRepository.findReviewById(id);

        if(oldReview == null){
            throw new ApiException("No review found for this id: " + id);
        }

        oldReview.setRating(review.getRating());
        oldReview.setComment(review.getComment());

        reviewRepository.save(oldReview);
    }

    public void deleteReview(Integer id){

        Review review = reviewRepository.findReviewById(id);

        if(review == null){
            throw new ApiException("No review found for this id: " + id);
        }

        reviewRepository.delete(review);
    }

    public Review getBookingReview(Integer bookingId){
        Review review = reviewRepository.findReviewByBookingId(bookingId);

        if (review == null) {
            throw new ApiException("No review found ");
        }
        return review;
    }


    public void likeReview(Integer reviewId){

        Review review = reviewRepository.findReviewById(reviewId);

        if(review == null){
            throw new ApiException("Review not found");
        }

        review.setLikes(review.getLikes()+1);
        reviewRepository.save(review);
    }

    public List<Review> getAllProviderReviews(Integer providerId){

        List<Review> reviews = reviewRepository.getAllProviderReviews(providerId);

        if(reviews == null){
            throw new ApiException("No reviews found");
        }

        return reviews;
    }

    public double getProviderAverageRating(Integer providerId){

        List<Review> reviews = reviewRepository.getAllProviderReviews(providerId);

        if(reviews.isEmpty()){
            throw new ApiException("No reviews found for this provider");
        }

        double sum = 0;

        for(Review r : reviews){
            sum += r.getRating();
        }

        return sum / reviews.size();
    }





}
