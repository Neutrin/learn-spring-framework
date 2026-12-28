package com.neutrin.learn_spring_framework.dependency_injection;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;


@Configuration
@ComponentScan
public class DependencyInjectionStarterClass {

    public static void main(String []args) {

        try(var context = new AnnotationConfigApplicationContext(DependencyInjectionStarterClass.class)) {

            //System.out.println(context.getBean(DependentClassFieldInjection.class));
            //System.out.println(context.getBean(DependentClassSetterInjection.class));
            System.out.println(context.getBean(DependentClassConstructorInjection.class));

        }
    }
}
