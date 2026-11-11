package com.example.CreationalPattern.SingleTonPattern.Solution;

public class AppSettings {
    //Step 1
    private static AppSettings instance;
    private String databaseURL;
    private String apiKey;
    //Step 2
    //make constructor private to prevent object creation
    private AppSettings(){
        //Read settings from a config file
        databaseURL = "myURL";
        apiKey = "myAPIKey";
    }

    //Step3 : Public static method to get the single instance of the class

    public static AppSettings getInstance(){
        if(instance == null){
            instance = new AppSettings();
        }
        return instance;
    }


    public String getDataBaseURL(){
        return databaseURL;
    }
    public String getAPIKey(){
        return apiKey;
    }
}
