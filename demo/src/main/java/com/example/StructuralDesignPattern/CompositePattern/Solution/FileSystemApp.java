package com.example.StructuralDesignPattern.CompositePattern.Solution;

public class FileSystemApp {
    public static void main(String[] args) {
        FileSystemComponent file1 = new File("file1.txt");
        FileSystemComponent file2 = new File("file2.txt");
        Folder folder = new Folder("documents");
        folder.addComponent(file1);
        folder.addComponent(file2);
        Folder subfolder = new Folder("Subfolder");
        File file3 = new File("file3");
        subfolder.addComponent(file3);
        folder.addComponent(subfolder);
        folder.showDetails();
    }
}
