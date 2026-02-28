package com.example.sampleproject;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication

public class SampleprojectApplication {

	public static void main(String[] args) {


        ApplicationContext Context  = SpringApplication.run(SampleprojectApplication.class, args);
        Dev obj = Context.getBean(Dev.class);
        obj.build();
	}

}
