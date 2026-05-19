package com.example.Home.Service.System.Repository;

import com.example.Home.Service.System.Model.Booking;
import jakarta.persistence.criteria.CriteriaBuilder;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.nio.file.attribute.UserPrincipalLookupService;
import java.util.List;

@Repository
public interface BookingRepository extends JpaRepository<Booking,Integer> {

    Booking findBookingById(Integer id);

    @Query("select b from Booking b where b.customerId=?1")
    List<Booking> getCustomerBookings(Integer customerId);

    @Query("select b from Booking b where b.status=?1")
    List<Booking> getBookingByStatus(String status);

    @Query("select b from Booking b where b.providerId=?1 and b.status=?2")
    List<Booking> getProviderBookings(Integer providerId , String status);

    @Query("select b from Booking b where b.customerId=?1 and b.status='COMPLETED'")
    List<Booking> findCompletedBookingsByCustomerId(Integer customerId);

    @Query("select b from Booking b where b.providerId=?1 and b.status='COMPLETED'")
    List<Booking> findCompletedBookingsByProviderId(Integer providerId);
}
