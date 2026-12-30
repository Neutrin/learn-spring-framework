package com.neutrin.learn_spring_framework.bean_scopes;

import org.springframework.stereotype.Component;

@Component
public class SingletonDependent {

    private DependencyOneSingleTon dependencyOneSingleTon;

    private DependencyOneSingleTon dependencyTwo;

    public SingletonDependent(DependencyOneSingleTon dependencyOneSingleTon,
                              DependencyOneSingleTon dependencyTwo){
        this.dependencyOneSingleTon = dependencyOneSingleTon;
        this.dependencyTwo = dependencyTwo;
    }
    @Override
    public String toString() {
        return " single ton example depedency one = " + this.dependencyOneSingleTon +
                " dependecy two " + this.dependencyTwo;

    }
}
