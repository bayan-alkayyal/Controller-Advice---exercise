package com.example.Home.Service.System.Repository;

import com.example.Home.Service.System.Model.Review;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ReviewRepository extends JpaRepository<Review,Integer> {

    Review findReviewById(Integer id);

    Review findReviewByBookingId(Integer bookingId);

    @Query("select r from Review r where r.providerId=?1 ")
    List<Review> getAllProviderReviews(Integer providerId);

}
