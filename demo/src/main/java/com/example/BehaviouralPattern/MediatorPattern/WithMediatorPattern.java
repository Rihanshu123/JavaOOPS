package com.example.BehaviouralPattern.MediatorPattern;

import java.util.ArrayList;
import java.util.List;

interface ChatMediator{
    void sendMessage(String msg, ChatUser user);
    void addUser(ChatUser user);
}
class ChatRoom implements ChatMediator{
    private List<ChatUser> users;
    public ChatRoom() {
        this.users = new ArrayList<>();
    }
    @Override 
    public void sendMessage(String msg, ChatUser sender) {
        for(ChatUser user : users){
            if(user != sender){            user.receiveMessage(msg, sender);
                user.receiveMessage(msg, sender);
            }
        }
    }

    @Override
    public void addUser(ChatUser user) {
        users.add(user);
    }

}
class ChatUser{
    private String name;
    private ChatMediator chatMediator;
    public ChatUser(String name, ChatMediator chatMediator){
        this.name = name;
        this.chatMediator = chatMediator;
    }
    public void sendMessage(String msg){
        chatMediator.sendMessage(msg,this);
    }
    public String GetName(){
        return name;
    }
    public void receiveMessage(String msg, ChatUser sender){
        System.out.println(this.name +" received a message " + msg + " from sender " + sender.GetName());
    }
}
public class WithMediatorPattern {
    public static void main(String[] args) {
        ChatMediator chatRoom = new ChatRoom();
        ChatUser rahul = new ChatUser("Rahul", chatRoom);
        ChatUser nakul = new ChatUser("nakul", chatRoom);
        ChatUser neha = new ChatUser("neha", chatRoom);
        ChatUser Amit = new ChatUser("amit", chatRoom);
        chatRoom.addUser(rahul);
        chatRoom.addUser(nakul);
        chatRoom.addUser(neha);
        chatRoom.addUser(Amit);
        rahul.sendMessage("Hi everyone");
    }
}
