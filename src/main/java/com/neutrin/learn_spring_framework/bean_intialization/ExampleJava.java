package com.neutrin.learn_spring_framework.bean_intialization;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.ComponentScan;

@ComponentScan
public class ExampleJava {

    public static void main(String []args) {

        try(var context = new AnnotationConfigApplicationContext(ExampleJava.class)) {
            System.out.println(" Initalization of beans started");
            // uncomment to see lazy initialization to see it working
           // context.getBean(LazyInitializationExample.class);
        }
    }
}
