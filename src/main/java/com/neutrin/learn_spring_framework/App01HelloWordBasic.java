package com.neutrin.learn_spring_framework;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class App01HelloWordBasic {
    public static void main(String[] args){
        var context = new AnnotationConfigApplicationContext(HelloWorldConfiguration.class);
        System.out.println("and the bean is " + context.getBean("name"));
        System.out.println(" and the age is " + context.getBean("age"));
        System.out.println("and the person becomes" + context.getBean("getPerson"));
        System.out.println(" and the address becomes " + context.getBean("address2"));
      //  System.out.println(" and the address becomes " + context.getBean(Address.class));
        System.out.println(" and the third person becomes " + context.getBean("person3Parameters"));
    }
}
