package com.neutrin.learn_spring_framework.bean_intialization;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class EagerInitializationExample {

    private DependencyOne dependencyOne;

    private DependencyTwo dependencyTwo;

    @Autowired
    public EagerInitializationExample(DependencyOne dependencyOne,
                                      DependencyTwo dependencyTwo ) {
        System.out.println(" eager initialization started");
        this.dependencyOne = dependencyOne;
        this.dependencyTwo = dependencyTwo;

    }

}
