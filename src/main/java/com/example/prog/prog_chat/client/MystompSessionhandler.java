package com.example.prog.prog_chat.client;

import com.example.prog.prog_chat.Message;
import org.springframework.messaging.simp.stomp.StompFrameHandler;
import org.springframework.messaging.simp.stomp.StompHeaders;
import org.springframework.messaging.simp.stomp.StompSession;
import org.springframework.messaging.simp.stomp.StompSessionHandlerAdapter;
import java.lang.reflect.Type;

public class MystompSessionhandler extends StompSessionHandlerAdapter {
    private final String username;

    public MystompSessionhandler(String username) {
        this.username = username;
    }

    @Override
    public void afterConnected(StompSession session, StompHeaders connectedHeaders) {
        System.out.println("Client connected to " + username);
        session.send("/app/connect", username);

        session.subscribe("/topic/messages", new StompFrameHandler(){

            @Override
            public Type getPayloadType(StompHeaders headers){
                return Message.class;
            }

            @Override
            public void handleFrame(StompHeaders headers, Object payload){
                try {
                    if(payload instanceof Message){
                        Message message =(Message) payload;
                        System.out.println("Recieved message: " +message.getUser() + ": " + message.getMessage());
                    }
                    else {
                        System.out.println("Recieved unknown message: " + payload.getClass());
                    }
                }catch (Exception e){
                    e.printStackTrace();
                }
            }

        });
        System.out.println("Client subscribed to /topic/messages");
    }

    @Override
    public void handleTransportError(StompSession session, Throwable exception) {
        exception.printStackTrace();
    }
}
