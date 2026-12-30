package com.neutrin.learn_spring_framework.bean_scopes;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.ComponentScan;

@ComponentScan
public class BeanScopeExamples {
    public static void main(String []args) {
        try(var context = new AnnotationConfigApplicationContext(BeanScopeExamples.class)) {

            System.out.println(context.getBean(SingletonDependent.class).toString());

            System.out.println(context.getBean(PrototypeDependent.class).toString());

        }
    }

}
