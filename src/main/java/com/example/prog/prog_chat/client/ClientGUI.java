package com.example.prog.prog_chat.client;

import com.example.prog.prog_chat.Message;

import java.util.concurrent.ExecutionException;

public class ClientGUI {
    public static void main(String[] args) throws ExecutionException, InterruptedException {
        MystompClient mystompClient= new MystompClient("tap");
        mystompClient.SendMessage(new Message("Hello World","tap"));
        
        mystompClient.disconnectUser("tap");
    }
}
