package com.example.LLDProjects.RideSharingApp.V2;

public class Passanger extends User{
    public Passanger(String name, String email, Location location) {
        super(name, email, location);
    }

    @Override
    public void notify(String msg) {
        System.out.println("Passanger "+ msg);
    }
    
}
