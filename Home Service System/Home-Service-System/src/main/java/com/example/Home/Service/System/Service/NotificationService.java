package com.example.Home.Service.System.Service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class NotificationService {

    private final WhatsAppService whatsappService;

    public void sendBookingConfirmation(String name, String phoneNumber, String categoryName){

        String message =
                "Hello *" + name + "* 👋\n\n" +
                        "✅ Your booking has been successfully confirmed.\n\n" +
                        "📌 Service: *" + categoryName + "*\n" +
                        "🏡 We are excited to serve you!\n\n" +
                        "If you have any questions, feel free to contact us anytime.";

        whatsappService.sendWhatsapp(phoneNumber, message);
    }

    public void sendBookingCancellation(String name, String phoneNumber, String categoryName, Integer bookingId){

        String message =
                "Hello *" + name + "* 👋\n\n" +
                        "❌ Your booking has been successfully cancelled.\n\n" +
                        "📌 Booking Details:\n" +
                        "- Booking ID: *" + bookingId + "*\n" +
                        "- Service: *" + categoryName + "* 🏡\n\n" +
                        "If you didn’t request this cancellation or need any help, please reply to us.\n\n" +
                        "We’re always here to help you 💙";

        whatsappService.sendWhatsapp(phoneNumber, message);
    }

    public void sendProviderBookingConfirmation(String providerName, String phoneNumber, String categoryName, Integer bookingId){

        String message =
                "Hello *" + providerName + "* 👋\n\n" +
                        "📢 You have a new confirmed booking!\n\n" +
                        "📌 Booking Details:\n" +
                        "- Booking ID: *" + bookingId + "*\n" +
                        "- Service: *" + categoryName + "* 🏡\n\n" +
                        "Please check your schedule and prepare for the service.\n\n" +
                        "Good luck 💙";

        whatsappService.sendWhatsapp(phoneNumber, message);
    }
}
