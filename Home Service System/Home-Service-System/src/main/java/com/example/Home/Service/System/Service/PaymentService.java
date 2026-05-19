package com.example.Home.Service.System.Service;

import com.example.Home.Service.System.Api.ApiException;
import com.example.Home.Service.System.Model.*;
import com.example.Home.Service.System.Repository.*;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PaymentService {

    private final PaymentRepository paymentRepository ;
    private final BookingRepository bookingRepository;
    private final ProviderRepository providerRepository;
    private final CustomerRepository customerRepository;
    private final CategoryRepository categoryRepository;
    private final NotificationService notificationService;
    private final EmailService emailService;

    public List<Payment> getPayments(){
        return paymentRepository.findAll();
    }


    public void addPayment(Payment payment){

        Booking booking = bookingRepository.findBookingById(payment.getBookingId());

        if(booking == null){
            throw new ApiException("No booking found");
        }

        paymentRepository.save(payment);
    }


    public void updatePayment(Integer id , Payment payment){

        Payment oldPayment = paymentRepository.findPaymentById(id);

        if(oldPayment == null){
            throw new ApiException("No payment found for this id: " + id);
        }

        oldPayment.setStatus(payment.getStatus());
        oldPayment.setTotalPrice(payment.getTotalPrice());
        oldPayment.setRefundAmount(payment.getRefundAmount());

        paymentRepository.save(oldPayment);
    }


    public void deletePayment(Integer id){

        Payment payment = paymentRepository.findPaymentById(id);

        if(payment == null){
            throw new ApiException("No payment found for this id: " + id);
        }

        paymentRepository.delete(payment);
    }


    public Payment createPayment(Integer bookingId){

        Booking booking = bookingRepository.findBookingById(bookingId);

        if(booking == null){
            throw new ApiException("Booking not found for this id: " + bookingId);
        }

        Provider provider = providerRepository.findProviderById(booking.getProviderId());

        if(provider == null){
            throw new ApiException("Provider not found");
        }

        double totalPrice = booking.getHours() * provider.getPricePerHour();

        Payment payment = new Payment();

        payment.setBookingId(bookingId);
        payment.setTotalPrice(totalPrice);
        payment.setStatus("PENDING");

        return paymentRepository.save(payment);

    }
    // Generate a payment invoice for the booking including the total service cost



    public void pay(Integer bookingId){

        Payment payment = paymentRepository.findPaymentByBookingId(bookingId);

        if(payment == null){
            throw new ApiException("Payment not found for booking id: " + bookingId);
        }

        if(payment.getStatus().equalsIgnoreCase("PAID")){
            throw new ApiException("Payment already completed");
        }

        payment.setStatus("PAID");
        paymentRepository.save(payment);

        Booking booking = bookingRepository.findBookingById(bookingId);

        if(booking == null){
            throw new ApiException("Booking not found");
        }

        if(booking.getStatus().equalsIgnoreCase("CANCELLED")){
            throw new ApiException("Cannot pay for a cancelled booking");
        }

        Customer customer = customerRepository.findCustomerById(booking.getCustomerId());
        Category category = categoryRepository.findCategoryById(booking.getCategoryId());
        Provider provider = providerRepository.findProviderById(booking.getProviderId());

        if(customer == null){
            throw new ApiException("No customer found");
        }

        if(category == null){
            throw new ApiException("No category found");
        }

        if(provider == null){
            throw new ApiException("No provider found");
        }

        booking.setStatus("CONFIRMED");
        bookingRepository.save(booking);

        notificationService.sendBookingConfirmation(customer.getName(),customer.getPhoneNumber(),category.getName());

        notificationService.sendProviderBookingConfirmation(provider.getName()
                                                          , provider.getPhoneNumber()
                                                          ,category.getName()
                                                          ,booking.getId());

        sendBookingDetailEmail(booking,customer,category,provider);
    }
    /*
       Process the payment and send notifications:
       a WhatsApp confirmation to the customer,
       a WhatsApp notification to the service provider about the new booking,
       and an email to the customer with the booking details

   */

    public void paymentCancel(Integer bookingId){
        Payment payment = paymentRepository.findPaymentByBookingId(bookingId);

        if(payment == null){
            throw new ApiException("Payment not found for booking id: " + bookingId);
        }

        if(!payment.getStatus().equalsIgnoreCase("PENDING")){
            throw new ApiException("Only pending payments can be cancelled");
        }

        payment.setStatus("CANCELLED");
        paymentRepository.save(payment);

    }


    public Payment refundValidation(Integer bookingId){

        Booking booking = bookingRepository.findBookingById(bookingId);

        if(booking == null){
            throw new ApiException("Booking not found for this id: " + bookingId);
        }

        Payment payment = paymentRepository.findPaymentByBookingId(bookingId);

        if(payment == null){
            throw new ApiException("Payment not found");
        }

        if(payment.getStatus().equalsIgnoreCase("REFUNDED")){
            throw new ApiException("Payment already refunded");
        }

        if(!payment.getStatus().equalsIgnoreCase("PAID")){
            throw new ApiException("Only paid payment can be refunded");
        }

        return payment;
    }


    public Payment fullRefund(Integer bookingId){

        Payment payment = refundValidation(bookingId);

        payment.setRefundAmount(payment.getTotalPrice());
        payment.setStatus("REFUNDED");
        paymentRepository.save(payment);

        return payment;
    }

    public Payment partialRefund(Integer bookingId){

        Payment payment = refundValidation(bookingId);

        Double refundAmount = payment.getTotalPrice() * 0.75;

        payment.setRefundAmount(refundAmount);
        payment.setStatus("REFUNDED");
        paymentRepository.save(payment);

        return payment;
    }


    public double totalRevenue(Integer providerId){

        Provider provider = providerRepository.findProviderById(providerId);

        if(provider==null){
            throw new ApiException("No provider found");
        }

        List<Booking> bookings = bookingRepository.findCompletedBookingsByProviderId(providerId);

        if(bookings.isEmpty()){
            return 0.0;
        }

        double totalRevenue = 0 ;

        for(Booking b : bookings){
            Payment payment = paymentRepository.findPaymentByBookingId(b.getId());

            if(payment == null){
                throw new ApiException("Payment not found for booking id: " + b.getId());
            }

             totalRevenue += payment.getTotalPrice();
        }
        return totalRevenue;

    }
    // Calculate provider's total revenue



    private void sendBookingDetailEmail(Booking booking , Customer customer , Category category , Provider provider){

        String subject = "Booking Confirmation - #" + booking.getId();

        String emailText =
                "Hello " + customer.getName() + " 👋\n\n" +
                        "✅ Your booking has been successfully confirmed!\n\n" +
                        "📌 Booking Details:\n" +
                        "- Booking ID: " + booking.getId() + "\n" +
                        "- Service: " + category.getName() + "\n" +
                        "- Provider: " + provider.getName() + "\n" +
                        "- Date & Time: " + booking.getBookingDateTime() + "\n" +
                        "- Duration: " + booking.getHours() + " hour(s)\n\n" +
                        "Thank you for choosing our service 💙";

        emailService.sendEmail(customer.getEmail(), subject, emailText);
    }


}
