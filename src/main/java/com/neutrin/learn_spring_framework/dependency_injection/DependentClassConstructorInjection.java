package com.neutrin.learn_spring_framework.dependency_injection;

import com.neutrin.learn_spring_framework.dependency_injection.dependencies.DependencyOne;
import com.neutrin.learn_spring_framework.dependency_injection.dependencies.DependencyTwo;
import org.springframework.stereotype.Component;

@Component
public class DependentClassConstructorInjection {

    private final DependencyOne dependencyOne;

    private final DependencyTwo dependencyTwo;

    public DependentClassConstructorInjection (DependencyOne dependencyOne,
                                                DependencyTwo dependencyTwo){

        this.dependencyOne = dependencyOne;
        this.dependencyTwo = dependencyTwo;
    }

    @Override
    public String toString() {
        return " dependency one " + this.dependencyOne + "/\n dependency two " + this.dependencyTwo;
    }
}
