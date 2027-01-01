package com.neutrin.learn_spring_framework.bean_lifecycle;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class FieldInjectionLifecycleDemo {

    @Autowired
    private LifecycleDependency dependency;

    public FieldInjectionLifecycleDemo() {
        System.out.println("constructor: dependency = " + dependency);
    }

    @PostConstruct
    public void init() {
        System.out.println("postConstruct: dependency = " + dependency);
    }

    @PreDestroy
    public void cleanup() {
        System.out.println("preDestroy: bean is about to be removed");
    }
}
