package com.example.LLDProjects.InMemoryFileSystem;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Deque;
import java.util.List;
import java.util.NoSuchElementException;

public class FileSystem {
    private Directory root;
    private Directory currenDirectory;
    public FileSystem() {
        root = new Directory("null", null);   
        currenDirectory = root;
    }
    public String pwd(){
        Directory current = currenDirectory;
        Deque<String> dq = new ArrayDeque<>();
        while(current != null && current != root){
            dq.addFirst(current.getName());
            current = current.getParent();
        }
        return "/"+String.join("/", dq);
    }
    public void cd(String path){
        FileSystemComponent node = resolvePath(path);
        if (!(node instanceof Directory)) {
        throw new IllegalArgumentException(
            "Cannot cd into a file"
        );
    }
        currenDirectory = (Directory)node;
    }
    private FileSystemComponent resolvePath(String path){
        if(path == null || path.isEmpty()){
            throw new IllegalArgumentException("Invalid path");
        }
        Directory current = path.startsWith("/") ? root : currenDirectory;
        String[] parts = path.split("/+");
        for(String part : parts){
            if(part.isEmpty() || part.equals(".")){
                continue;
            }
            if(part.equals("..")){
                if(current.getParent() != null){
                    current = current.getParent();
                }
                continue;
            }
            FileSystemComponent child = current.getChild(part);
            if (child == null) {
            throw new NoSuchElementException(
                "Path does not exist: " + part
                );
            }

            if (!(child instanceof Directory)
                    && !part.equals(parts[parts.length - 1])) {
                throw new IllegalArgumentException(
                    "Not a directory: " + part
                );
            }

            if (!(child instanceof Directory)) {
                return child;
            }

            current = (Directory) child;
        }
        return current;
    }
    public List<String> ls(){
        return ls(".");
    }
    public List<String> ls(String path){
        FileSystemComponent node = resolvePath(path);
        List<String> res = new ArrayList<>();
        if(node instanceof File){
            res.add(node.getName());
            return res;
        }
        Directory directoryNode = (Directory)node;
        for(FileSystemComponent child : directoryNode.getChildren()){
            res.add(child.getName());
        }
        Collections.sort(res);
        return res;
    }
    //Implementing mkdir() and touch()
    private static class ParentAndName 
    {
        Directory parent;
        String name;
        ParentAndName(Directory parent, String name) {
            this.parent = parent;
            this.name = name;
        }
    }
    public ParentAndName resolver(String path){
        if(path.isEmpty() || path == null || path.equals("/")){
            throw new IllegalArgumentException("Invalid path.");
        }
        int lastSlash = path.lastIndexOf("/");
        String parentPath;
        String name;
        if(lastSlash == -1){
            parentPath = ".";
            name = path;
        }
        else{
            name = path.substring(lastSlash+1);
            parentPath = (lastSlash == 0)
            ? "/"
            : path.substring(0, lastSlash);

        }
        if (name.isEmpty() || name.equals(".") || name.equals("..")) {
            throw new IllegalArgumentException("Invalid name");
        }
        FileSystemComponent parentNode = resolvePath(parentPath);
        if(!(parentNode instanceof Directory)){
            throw new IllegalArgumentException("parent is not a directory");
        }
        return new ParentAndName((Directory)parentNode, name);
    }
    //Implement mkdir
    public void mkdir(String path){
        ParentAndName parentAndName = resolver(path);
        Directory parent = parentAndName.parent;
        if(parent.hasChild(parentAndName.name)){
            throw new IllegalArgumentException("Directory or file already exists.");
        }
        Directory newDirectory = new Directory(parentAndName.name, parent);
        parent.addChild(newDirectory);
    }
    //Implement touch
    public void touch(String path){
        ParentAndName parentAndName = resolver(path);
        Directory parent = parentAndName.parent;
        FileSystemComponent existing = parent.getChild(parentAndName.name);
        if(existing != null){
            if(existing instanceof File){
                return;
            }
            throw new IllegalArgumentException("A directory with this name already exists.");
        }
        File file = new File(parentAndName.name, parent);
        parent.addChild(file);
    }

}
