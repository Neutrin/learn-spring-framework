package com.neutrin.learn_spring_framework.PreAndPostContructExample;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.stereotype.Component;

@ComponentScan
@Component
public class PreAndPostContructStarterClass {
    public static void main(String []args) {

        try(var context = new AnnotationConfigApplicationContext(PreAndPostContructStarterClass.class)) {


        }
    }
}
