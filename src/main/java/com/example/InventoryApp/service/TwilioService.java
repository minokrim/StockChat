package com.example.InventoryApp.service;

import java.util.HashMap;

import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.twilio.Twilio;

import com.twilio.type.PhoneNumber;

import jakarta.annotation.PostConstruct;

// import com.twilio.rest.api.v2010.account.Message;

import com.twilio.twiml.MessagingResponse;
import com.twilio.twiml.messaging.Body;
import com.twilio.twiml.messaging.Message;



import static spark.Spark.*;

@Service
public class TwilioService {

    @Value("${twilio_account_sid}")
    private String twilio_account_sid;

    @Value("${twilio_auth_token}")
    private  String twilio_auth_token;
    
    @PostConstruct
    public void init() { 
	Twilio.init(twilio_account_sid,twilio_auth_token);
    }

    // public void sendToMessage(String PhoneNumber){
	// Message message =
	// 	Message.creator(
	// 			new PhoneNumber("whatsapp:+17053133017"),
	// 			new PhoneNumber("whatsapp:+14155238886"),
	// 			(String) null
	// 	)
	// 	.setContentSid("HXb5b62575e6e4ff6129ad7c8efe1f983e")
	// 	.setContentVariables(new JSONObject(new HashMap<String, Object>() {{
	// 			put("1", "22 July 2026");
	// 			put("2", "3:15pm");
	// 	}}).toString())
	// 	.create();

	// System.out.println(message.getSid());

	// }

    public void receiveMessage(){
        get("/", (req, res) -> "Hello Web");

        post("/whatsapp", (req, res) -> {
            res.type("application/xml");
            Body body = new Body.Builder("Message received! Hello again from the Twilio Sandbox for WhatsApp.")
                    .build();
            Message whatsapp = new Message.Builder()
                    .body(body)
                    .build();
            MessagingResponse twiml = new MessagingResponse.Builder()
                    .message(whatsapp)
                    .build();
            return twiml.toXml();
        });
    }
}




