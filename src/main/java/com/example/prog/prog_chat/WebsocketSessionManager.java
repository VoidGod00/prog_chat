package com.example.prog.prog_chat;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class WebsocketSessionManager {
    private final ArrayList<String> activeUsern = new ArrayList<>();
    private final SimpMessagingTemplate MessagingTemplate;

    @Autowired
    public WebsocketSessionManager(SimpMessagingTemplate MessagingTemplate) {
        this.MessagingTemplate = MessagingTemplate;
    }

    public void addUser(String username){
        activeUsern.add(username);
    }

    public void removeUser(String username){
        activeUsern.remove(username);
    }

    public void broadcastActiveUsers(){
        System.out.println("broadcast active users to topic/users "+ activeUsern);
        MessagingTemplate.convertAndSend("/topic/users",activeUsern);

    }
}

