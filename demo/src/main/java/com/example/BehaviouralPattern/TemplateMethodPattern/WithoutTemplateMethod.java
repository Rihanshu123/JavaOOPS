package com.example.BehaviouralPattern.TemplateMethodPattern;

//CSV Parser
class CSVParser{
    public void parse(){
        openFile();
        //CSV specific parsing logic
        System.out.println("parsing a CSV file.");
        closeFile(); 
    }
    public void openFile(){
        System.out.println("Opening file.");
    }
    public void closeFile(){
        System.out.println("Closing the file.");
    }
}

class JSONParser{
    public void parse(){
        openFile();
        //JSON specific parsing logic
        System.out.println("parsing a JSON file.");
        closeFile(); 
    }
    public void openFile(){
        System.out.println("Opening file.");
    }
    public void closeFile(){
        System.out.println("Closing the file.");
    }
}
public class WithoutTemplateMethod {
    public static void main(String[] args) {
        CSVParser csvParser = new CSVParser();
        csvParser.parse();
        JSONParser jsonParser = new JSONParser();
        jsonParser.parse();
        //Now this works, but there is code duplication.

    }
}
