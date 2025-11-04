package com.calculator;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.calculator.config.AnnotationConfig;
import com.calculator.controller.HomeController;

public class App {
    public static void main( String[] args ){
        
    	ApplicationContext container = new AnnotationConfigApplicationContext(AnnotationConfig.class);
    	HomeController hc = container.getBean(HomeController.class);
    	hc.control();
    }
}
