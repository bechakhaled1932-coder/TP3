package com.example.demo;

public class Player {
    public int id ;
    public String name ;
    public void setId(int id){
        this.id = id;
    }

    public int getId(){
        return id;
    }

    public void setName(String name){
        this.name=name;
    }

    public String getName(){
        return name ;
    }

    public Player (int id , String name){
        this.id=id;
        this.name=name;
    }
}
