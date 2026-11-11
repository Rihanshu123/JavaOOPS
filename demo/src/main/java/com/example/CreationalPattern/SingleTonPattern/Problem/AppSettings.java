package com.example.CreationalPattern.SingleTonPattern.Problem;

public class AppSettings {
    private String databaseURL;
    private String apiKey;
    public AppSettings(){
        //Read settings from a config file
        databaseURL = "myURL";
        apiKey = "myAPIKey";
    }
    public String getDataBaseURL(){
        return databaseURL;
    }
    public String getAPIKey(){
        return apiKey;
    }

}
