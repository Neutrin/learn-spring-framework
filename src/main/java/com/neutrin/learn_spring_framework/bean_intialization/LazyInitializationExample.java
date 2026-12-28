package com.neutrin.learn_spring_framework.bean_intialization;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

@Component
@Lazy
public class LazyInitializationExample {

    private DependencyOne dependencyOne;

    private DependencyTwo dependencyTwo;

    @Autowired
    public LazyInitializationExample(DependencyOne dependencyOne,
                                     DependencyTwo dependencyTwo){
        System.out.println(" lazy intialization started");
        this.dependencyOne = dependencyOne;
        this.dependencyTwo = dependencyTwo;
    }
}
