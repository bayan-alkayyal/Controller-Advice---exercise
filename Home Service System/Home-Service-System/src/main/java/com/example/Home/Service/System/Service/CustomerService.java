package com.example.Home.Service.System.Service;

import com.example.Home.Service.System.Api.ApiException;
import com.example.Home.Service.System.Model.Booking;
import com.example.Home.Service.System.Model.Customer;
import com.example.Home.Service.System.Repository.BookingRepository;
import com.example.Home.Service.System.Repository.CustomerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CustomerService {

    private final CustomerRepository customerRepository ;
    private final BookingRepository bookingRepository;

    public List<Customer> getCustomers(){
        return customerRepository.findAll();
    }

    public void addCustomer(Customer customer){
        customer.setWalletBalance(0.0);
        customerRepository.save(customer);
    }

    public void updateCustomer(Integer id , Customer customer){

        Customer oldCustomer = customerRepository.findCustomerById(id);

        if(oldCustomer == null){
            throw new ApiException("No customer found for this id: " + id);
        }

        oldCustomer.setName(customer.getName());
        oldCustomer.setPhoneNumber(customer.getPhoneNumber());
        oldCustomer.setEmail(customer.getEmail());
        oldCustomer.setAddress(customer.getAddress());

        customerRepository.save(oldCustomer);
    }

    public void deleteCustomer(Integer id){

        Customer customer = customerRepository.findCustomerById(id);

        if(customer == null){
            throw new ApiException("No customer found for this id: " + id);
        }

        customerRepository.delete(customer);
    }


    public Integer countNumOfCompletedBooking(Integer customerId){

        List<Booking> booking = bookingRepository.findCompletedBookingsByCustomerId(customerId);
        return booking.size();
    }

    public void addWalletBalance(Integer customerId , Double balance){

        Customer customer = customerRepository.findCustomerById(customerId);

        if(customer == null){
            throw new ApiException("No customer found");
        }

        customer.setWalletBalance(customer.getWalletBalance() + balance);
        customerRepository.save(customer);
    }






}
