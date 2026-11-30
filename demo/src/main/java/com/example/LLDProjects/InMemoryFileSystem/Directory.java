package com.example.LLDProjects.InMemoryFileSystem;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

public class Directory extends FileSystemComponent{
    private Map<String, FileSystemComponent> children;
    public Directory(String name, Directory parent) {
        super(name, parent);
        children = new HashMap<>();
    }
    public void addChild(FileSystemComponent node){
        if (children.containsKey(node.getName())) {
            throw new IllegalArgumentException(
                "File or directory already exists"
            );
        }
        children.put(node.getName(), node);
    }
    public FileSystemComponent getChild(String name){
        return children.get(name);
    }
    public Collection<FileSystemComponent> getChildren(){
        return children.values();
    }
    public boolean hasChild(String name){
        return children.containsKey(name);
    }
    public void removeChild(String name){
        children.remove(name);
    }
}
