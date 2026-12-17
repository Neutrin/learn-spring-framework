package com.neutrin.learn_spring_framework;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Component;

record Person(String name, int age, Address  address) {}

record Address(String firstLine, String city) {}
@Configuration
public class HelloWorldConfiguration {


    @Bean
    public String name() {
        return "nitin";
    }

    @Bean
    public int age() {
        return 31;
    }

    @Bean
    public Person getPerson() {
        return  new Person("Nitin", 31, new Address("some random place ", "New delhi"));
    }

    @Bean(name = "address2")
    public Address address() {
        return new Address("Shyam vihar phase 2", "New delhi");
    }

    @Bean
    public Person name2PersonCall() {
        return new Person(name(), age(), address());
    }

    @Bean(name = "address3")
    public Address address3() {
        return new Address("motinagar", "hyderabad");
    }

    @Bean
    public Person person3Parameters(String name, int age, Address address3) {
        return new Person(name, age, address3);
    }
}
