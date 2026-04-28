package com.example.demo.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String name;
    private int percentage;

    public int getId(){
        return this.id;
    }
    public String getName(){
        return  this.name;
    }

    public int getPercentage(){
        return this.percentage;
    }
    public void  setPercentage(int per){
        this.percentage = per;
    }
}
