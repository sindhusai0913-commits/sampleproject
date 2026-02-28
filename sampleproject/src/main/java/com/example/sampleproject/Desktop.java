package com.example.sampleproject;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
//@Primary
public class Desktop implements Computer {


    public void compile(){

        System.out.print("i am compiling the program");
    }
}
