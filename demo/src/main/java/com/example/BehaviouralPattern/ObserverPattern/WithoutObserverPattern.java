package com.example.BehaviouralPattern.ObserverPattern;

class DirectDisplayDevice{
    public void ShowTemp(float temp){
        System.out.println("Current temp" + temp + "C");
    }
}
class WeatherStation{
    private float temperature;
    private DirectDisplayDevice displayDevice;
    public WeatherStation(DirectDisplayDevice displayDevice){
        this.displayDevice = displayDevice;
    }
    public void SetTemperature(float temp){
        this.temperature = temp;
        NotifyDevice();
    }
    public void NotifyDevice(){
        displayDevice.ShowTemp(temperature);
    }
}
public class WithoutObserverPattern {
    public static void main(String[] args) {
        DirectDisplayDevice device = new DirectDisplayDevice();
        WeatherStation station = new WeatherStation(device);
        //Tight coupling bw station and device. If we want to add more devices, we will need to change weather station.
        station.SetTemperature(26);
        station.SetTemperature(30);
    }
}
