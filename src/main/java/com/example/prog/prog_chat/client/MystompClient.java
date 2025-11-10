package com.example.prog.prog_chat.client;

import com.example.prog.prog_chat.Message;
import org.springframework.messaging.converter.MappingJackson2MessageConverter;
import org.springframework.messaging.simp.stomp.StompSession;
import org.springframework.messaging.simp.stomp.StompSessionHandler;
import org.springframework.web.socket.client.standard.StandardWebSocketClient;
import org.springframework.web.socket.messaging.WebSocketStompClient;
import org.springframework.web.socket.sockjs.client.SockJsClient;
import org.springframework.web.socket.sockjs.client.Transport;
import org.springframework.web.socket.sockjs.client.WebSocketTransport;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;

public class MystompClient {
    private StompSession session;
    private String username;

    public MystompClient(String username) throws ExecutionException, InterruptedException {
        this.username = username;

        List<Transport> transports = new ArrayList<>();
        transports.add(new WebSocketTransport(new StandardWebSocketClient()));

        SockJsClient sockJsClient = new SockJsClient(transports);
        WebSocketStompClient stompClient = new WebSocketStompClient(sockJsClient);
        stompClient.setMessageConverter(new MappingJackson2MessageConverter());

        StompSessionHandler sessionHandler= new MystompSessionhandler(username);
        String url = "ws://localhost:8080/websocket";

        session = stompClient.connectAsync(url, sessionHandler).get();


    }

    public void SendMessage(Message message){
        try {
            session.send("/app/message",message);
            System.out.println("Message sent: " + message.getMessage());
        }catch (Exception e){
            e.printStackTrace();
        }
    }

    public void disconnectUser(String username){
        session.send("/app/disconnect",username);
        System.out.println("Disconnected User " + username);
    }

}
