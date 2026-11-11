package com.example.CreationalPattern.SingleTonPattern.Solution;

public class SingletonPattern {
    public static void main(String[] args) {
        AppSettings appSettings = AppSettings.getInstance();
        AppSettings appSettings2 = AppSettings.getInstance();
        System.out.println(appSettings.getAPIKey());
        System.out.println(appSettings2.getAPIKey());

        System.out.println(appSettings == appSettings2);
    }
}
