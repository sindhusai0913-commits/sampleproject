package com.example.sampleproject;

import org.springframework.stereotype.Component;

@Component
public class Laptop implements Computer {


    public void compile(){
        System.out.print("i want to compile");
    }
}
