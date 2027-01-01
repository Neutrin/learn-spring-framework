package com.neutrin.learn_spring_framework.bean_lifecycle;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.ComponentScan;

@ComponentScan
public class LifecycleExample {
    public static void main(String[] args) {
        try (var context = new AnnotationConfigApplicationContext(LifecycleExample.class)) {
            context.getBean(FieldInjectionLifecycleDemo.class);
        }
    }
}
