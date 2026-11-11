package com.example.CreationalPattern.SingleTonPattern.Problem;

public class WithoutSingleTonPattern {
    public static void main(String[] args) {
        AppSettings appSettings = new AppSettings();
        AppSettings appSettings2 = new AppSettings();
        System.out.println(appSettings.getAPIKey());
        System.out.println(appSettings2.getAPIKey());
    }
    //1. It leads to more memory unnecessarily.
    //2. If we have a setter method then these objects can print different values also

}
