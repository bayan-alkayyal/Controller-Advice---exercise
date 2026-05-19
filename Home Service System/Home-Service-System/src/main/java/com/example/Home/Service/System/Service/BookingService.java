package com.example.Home.Service.System.Service;

import com.example.Home.Service.System.Api.ApiException;
import com.example.Home.Service.System.Model.*;
import com.example.Home.Service.System.Repository.*;
import jakarta.persistence.criteria.CriteriaBuilder;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class BookingService {

    private final BookingRepository bookingRepository ;
    private final CustomerRepository customerRepository;
    private final CategoryRepository categoryRepository;
    private final ProviderRepository providerRepository;
    private final PaymentService paymentService;
    private final NotificationService notificationService;


    public List<Booking> getBookings(){
        return bookingRepository.findAll();
    }

    public void addBooking(Booking booking){

        Customer customer = customerRepository.findCustomerById(booking.getCustomerId());

        if(customer == null){
            throw new ApiException("No customer found");
        }

        Category category = categoryRepository.findCategoryById(booking.getCategoryId());

        if(category == null){
            throw new ApiException("No category found");
        }

        Provider provider = providerRepository.findProviderById(booking.getProviderId());

        if(provider == null){
            throw new ApiException("No provider found");
        }

        checkCustomerConflict(
                booking.getCustomerId(),
                booking.getBookingDateTime(),
                booking.getHours()
        );
        // Check if the customer already has a booking conflict at the same time


        booking.setStatus("PENDING");
        bookingRepository.save(booking);

        paymentService.createPayment(booking.getId());
        // Create payment invoice for the booking


    }//create new booking

    public void updateBooking(Integer id , Booking booking){

        Booking oldBooking = bookingRepository.findBookingById(id);

        if(oldBooking == null){
            throw new ApiException("No booking found for this id: " + id);
        }

        if(oldBooking.getStatus().equalsIgnoreCase("IN_PROGRESS") ||
                oldBooking.getStatus().equalsIgnoreCase("COMPLETED") ||
                oldBooking.getStatus().equalsIgnoreCase("CANCELLED")) {
            throw new ApiException("Cannot update booking in its current status: " + oldBooking.getStatus());
        }

        oldBooking.setBookingDateTime(booking.getBookingDateTime());
        oldBooking.setHours(booking.getHours());

        bookingRepository.save(oldBooking);
    }

    public void deleteBooking(Integer id){

        Booking booking = bookingRepository.findBookingById(id);

        if(booking == null){
            throw new ApiException("No booking found for this id: " + id);
        }

        bookingRepository.delete(booking);
    }


    public Booking validateBooking(Integer bookingId){

        Booking booking = bookingRepository.findBookingById(bookingId);

        if(booking == null){
            throw new ApiException("Booking not found");
        }

        return booking ;
    }


    public void startBooking(Integer bookingId){

        Booking booking = validateBooking(bookingId);

        if(!booking.getStatus().equalsIgnoreCase("CONFIRMED")){
            throw new ApiException("Service can only start if it is CONFIRMED (Paid)");
        }

        Provider provider = providerRepository.findProviderById(booking.getProviderId());

        if(provider == null){
            throw new ApiException("Provider not found");
        }

        provider.setIsAvailable(false);
        providerRepository.save(provider);

        booking.setStatus("IN_PROGRESS");
        bookingRepository.save(booking);

    }


    public void completeBooking(Integer bookingId){

        Booking booking = validateBooking(bookingId);

        if(booking.getStatus().equalsIgnoreCase("COMPLETED")){
            throw new ApiException("Service already completed");
        }

        if(!booking.getStatus().equalsIgnoreCase("IN_PROGRESS")){
            throw new ApiException("Service must be in progress to be completed");
        }


        Provider provider = providerRepository.findProviderById(booking.getProviderId());

        if(provider == null){
            throw new ApiException("Provider not found");
        }

        provider.setIsAvailable(true);
        providerRepository.save(provider);

        booking.setStatus("COMPLETED");
        bookingRepository.save(booking);
    }


    public void cancelBooking(Integer bookingId){

        Booking booking = validateBooking(bookingId);

        if(booking.getStatus().equalsIgnoreCase("CANCELLED")){
            throw new ApiException("Booking already cancelled");
        }

        if(!booking.getStatus().equalsIgnoreCase("CONFIRMED") &&
                !booking.getStatus().equalsIgnoreCase("PENDING")){
            throw new ApiException("Only pending or confirmed bookings can be cancelled");
        }

        if(booking.getStatus().equalsIgnoreCase("CONFIRMED")) {

            LocalDateTime now = LocalDateTime.now();

            LocalDateTime bookingDateTime = booking.getBookingDateTime();

            long difference = Duration.between(now, bookingDateTime).toHours();
            // Calculate the difference in hours between the current time and the booking time

            if (difference < 0) {
                throw new ApiException("Invalid booking time");
            }

            if (difference >= 24) {
                paymentService.fullRefund(bookingId);
            }

            else {
                paymentService.partialRefund(bookingId);
            }

            /* Full refund of the service price if the booking is canceled more than 24 hours before the scheduled time
               or Refund 75% of the service price if the booking is canceled less than 24 hours before the scheduled time
            */
        }

            booking.setStatus("CANCELLED");
            bookingRepository.save(booking);

            Customer customer = customerRepository.findCustomerById(booking.getCustomerId());
            Category category = categoryRepository.findCategoryById(booking.getCategoryId());


       notificationService.sendBookingCancellation(customer.getName(),customer.getPhoneNumber(),category.getName(),booking.getId());
       // Send a WhatsApp notification to the customer confirming the booking cancellation
    }


    public List<Booking> getCustomerBookings(Integer customerId){

        List<Booking> customerBookings = bookingRepository.getCustomerBookings(customerId);

        if(customerBookings.isEmpty()){
            throw new ApiException("No booking found for this customer id: " +customerId);
        }

        return customerBookings;
    }

    public List<Booking> getProviderBookings(Integer providerId , String status){

        List<Booking> providerBookings = bookingRepository.getProviderBookings(providerId, status);

        if(providerBookings.isEmpty()){
            throw new ApiException("No bookings found");
        }
        return  providerBookings;
    }
    // Retrieve bookings for a specific provider filtered by status



    public void checkCustomerConflict(Integer customerId , LocalDateTime newBookingStart , Integer hours){

        List<Booking> customerBooking = bookingRepository.getCustomerBookings(customerId);

        LocalDateTime newBookingEnd = newBookingStart.plusHours(hours);

        for(Booking b : customerBooking){

            LocalDateTime existingStart = b.getBookingDateTime();
            LocalDateTime existingEnd = b.getBookingDateTime().plusHours(b.getHours());

            boolean isOverlap = newBookingStart.isBefore(existingEnd) && newBookingEnd.isAfter(existingStart);
            // Check for any conflict between the new booking time and existing bookings

            if(isOverlap){
                throw new ApiException("This time slot is not available");
            }
        }
    }
    // This method is used to check booking time availability before creating a new booking.
// It can be called by the customer to ensure there is no time conflict prior to submitting the booking request.


    public List<Booking> getBookingByStatus(String status){

        List<Booking> bookings = bookingRepository.getBookingByStatus(status);

        if(bookings.isEmpty()){
            throw new ApiException("No booking found");
        }
        return bookings;
    }

    public void bookUsingWallet(Booking booking){

        Provider provider = providerRepository.findProviderById(booking.getProviderId());

        if(provider == null){
            throw new ApiException("Provider not found");
        }

        Customer customer = customerRepository.findCustomerById(booking.getCustomerId());

        if(customer == null){
            throw new ApiException("Customer not found");
        }

        Double totalPrice = provider.getPricePerHour() * booking.getHours();

        if(customer.getWalletBalance() < totalPrice){
            throw new ApiException("Insufficient balance in your wallet");
        }

        customer.setWalletBalance(customer.getWalletBalance() - totalPrice);
        customerRepository.save(customer);

        this.addBooking(booking);

    }



    }






