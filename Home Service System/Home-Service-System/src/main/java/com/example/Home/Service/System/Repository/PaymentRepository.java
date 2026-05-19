package com.example.Home.Service.System.Repository;

import com.example.Home.Service.System.Model.Payment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PaymentRepository extends JpaRepository<Payment,Integer> {

    Payment findPaymentById(Integer id);

    Payment findPaymentByBookingId(Integer bookingId);

    @Query("select p from Payment p where p.status=?1")
    List<Payment> getByStatus(String status);
}
