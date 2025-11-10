package com.example.prog.prog_chat;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;

@Controller
public class WebSocketController {
    private final SimpMessagingTemplate MessagingTemplate;
    private final WebsocketSessionManager sessionManager;

    @Autowired
    public WebSocketController(SimpMessagingTemplate MessagingTemplate, WebsocketSessionManager sessionManager) {
        this.MessagingTemplate = MessagingTemplate;
        this.sessionManager = sessionManager;
    }

    @MessageMapping("/message")
    public void handleMessage(Message message){
        System.out.println("Received Message from user: " + message.getUser() + ": " + message.getMessage());
        MessagingTemplate.convertAndSend("/topic/message", message);
        System.out.println("Sent message to /topic/messages: " + message.getUser() + ": " + message.getMessage());

    }

    @MessageMapping("/connect")
    public void connectUser(String username){
        sessionManager.addUser(username);
        sessionManager.broadcastActiveUsers();
        System.out.println("Connected user " + username);
    }

    @MessageMapping("/disconnect")
    public void disconnectUser(String username){
        sessionManager.removeUser(username);
        sessionManager.broadcastActiveUsers();
        System.out.println("Disconnected user " + username);
    }
}
