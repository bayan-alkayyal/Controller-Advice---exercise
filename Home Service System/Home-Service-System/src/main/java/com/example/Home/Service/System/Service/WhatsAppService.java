package com.example.Home.Service.System.Service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestTemplate;

@Service
public class WhatsAppService {

    @Value("${INSTANCE_ID}")
    private String instanceId;

    @Value("${TOKEN}")
    private String token;
    public void sendWhatsapp(String phoneNumber, String message){

        String cleanPhoneNumber = formatPhoneNumber(phoneNumber);

        RestTemplate restTemplate = new RestTemplate();
        String url = "https://api.ultramsg.com/" + instanceId + "/messages/chat";

        MultiValueMap<String, String> params = new LinkedMultiValueMap<>();
        params.add("token", token);
        params.add("to", cleanPhoneNumber);
        params.add("body", message);

        try {
            restTemplate.postForObject(url, params, String.class);
        } catch (Exception e) {
            System.err.println("[WhatsApp Error]: " + e.getMessage());
        }
    }

    private String formatPhoneNumber(String phoneNumber){

        String clean = phoneNumber.replace("+", "").trim();

        if (clean.startsWith("05")) {
            clean = "966" + clean.substring(1);
        }

        return clean;
    }
}
