package com.example.LLDProjects.InMemoryFileSystem;

public class Main {
    public static void main(String[] args) {
        FileSystem fs = new FileSystem();
        fs.mkdir("/home");
        fs.mkdir("/home/user");
        fs.mkdir("/home/user/documents");

        fs.cd("/home/user");

        fs.touch("notes.txt");
        fs.mkdir("projects");

        System.out.println(fs.pwd());

        System.out.println(fs.ls());

        fs.cd("documents");

        System.out.println(fs.pwd());

        fs.cd("../projects");

        System.out.println(fs.pwd());

        fs.cd("/");

        System.out.println(fs.ls());
    }
}
