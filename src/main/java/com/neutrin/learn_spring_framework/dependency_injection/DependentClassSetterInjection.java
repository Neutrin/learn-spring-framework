package com.neutrin.learn_spring_framework.dependency_injection;

import com.neutrin.learn_spring_framework.dependency_injection.dependencies.DependencyOne;
import com.neutrin.learn_spring_framework.dependency_injection.dependencies.DependencyTwo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Component;

@Component
public class DependentClassSetterInjection {

    private DependencyOne dependencyOne;

    private DependencyTwo dependencyTwo;

    @Autowired
    public void setDependencyOne(DependencyOne dependencyOne){
        this.dependencyOne = dependencyOne;
    }

    @Autowired
    public void setDependencyTwo(DependencyTwo dependencyTwo){
        this.dependencyTwo = dependencyTwo;
    }

    @Override
    public String toString() {
        return "dependency one " + dependencyOne + "/\n" + " dependency two " + dependencyTwo;
    }
}
