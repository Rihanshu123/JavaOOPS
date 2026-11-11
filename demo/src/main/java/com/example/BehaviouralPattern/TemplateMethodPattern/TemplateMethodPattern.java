package com.example.BehaviouralPattern.TemplateMethodPattern;

abstract class DataParser{
    public final void parse(){
        openFile();
        parseData();
        closeFile();
    }
    protected void openFile(){
        System.out.println("Opening file.");
    }
    protected void closeFile(){
        System.out.println("Closing File");
    }
    //making it abstract means child class must provide an implementation for this
    protected abstract void parseData();
}
//CSV Parser
class CSVParser2 extends DataParser{
    @Override
    protected void parseData() 
    {
        System.out.println("Parsing CSV data.");
    }
}
//JSON Parser
class JSONParser2 extends DataParser{
    @Override
    protected void parseData() 
    {
        System.out.println("Parsing JSON data.");
    }
}
public class TemplateMethodPattern {
    public static void main(String[] args) {
        DataParser csvParser = new CSVParser2();
        DataParser jsonParser = new JSONParser2();
        csvParser.parse();
        jsonParser.parse();
    }
}

