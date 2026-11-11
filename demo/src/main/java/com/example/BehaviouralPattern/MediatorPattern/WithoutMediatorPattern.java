package com.example.BehaviouralPattern.MediatorPattern;

//Chat System
class User{
    private String name;
    public User(String name){
        this.name = name;
    }
    public void sendMessage(String msg, User recepient){
        System.out.println("this.name" + "sending msg to" + recepient.name);
    }
    public String GetName(){
        return name;
    }
}
public class WithoutMediatorPattern {
    public static void main(String[] args) {
        User rakul = new User("Rahul");
        User amit = new User("amit");
        User neha = new User("Neha");

        //suppose rahul wants to send message so he will send it to all other users
        rakul.sendMessage("Hello", neha);
        rakul.sendMessage("HElllo", amit);
    }
}
