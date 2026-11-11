package com.example.BehaviouralPattern.ObserverPattern;

import java.util.LinkedList;
import java.util.List;

//Observer interface
interface Observer{
    void Update(float temp);
}
//subject interface
interface Subject{
    void attach(Observer obs);
    void detach(Observer obs);
    void NotifyObserver();
}
//Weather station
class WeatherStationIn implements Subject{

    private float temperature;
    private List<Observer> observerList;
    public WeatherStationIn() {
        observerList= new LinkedList<>();
    }
    public void setTemperature(float temperature){
        this.temperature  = temperature;
        NotifyObserver();
    }
    @Override
    public void attach(Observer obs) {
        // TODO Auto-generated method stub
        observerList.add(obs);
    }

    @Override
    public void detach(Observer obs) {
        // TODO Auto-generated method stub
        observerList.remove(obs);
    }

    @Override
    public void NotifyObserver() {
        // TODO Auto-generated method stub
        for(Observer obs : observerList){
            obs.Update(temperature); //RunTime polymorphism
        }
    }
}
class DisplayDevice implements Observer{
    String name;
    public DisplayDevice(String devicename) {
        this.name = devicename;
    }
    @Override
    public void Update(float temp) {
        // TODO Auto-generated method stub
        System.out.println("Temperature on " + name + " is :" + temp);
    }

}
class MobileDevice implements Observer{

    @Override
    public void Update(float temp) {
        // TODO Auto-generated method stub
        System.out.println("Temperature on mobile is : "+ temp);
    }

}
public class ObserverPatternExample {
    public static void main(String[] args) {
        //Independent creation of weather station with losse coupling
        //Publisher
        WeatherStationIn weatherStation = new WeatherStationIn();
        //Subscriber
        DisplayDevice device = new DisplayDevice("SamsungLCD");
        MobileDevice mobileDevice = new MobileDevice();
        //Attach
        weatherStation.attach(device);
        weatherStation.attach(mobileDevice);
        //Set temp
        weatherStation.setTemperature(25);
        //detach
        weatherStation.detach(mobileDevice);
        weatherStation.setTemperature(26);
    }
}
