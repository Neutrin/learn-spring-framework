package com.neutrin.learn_spring_framework.dependency_injection;

import com.neutrin.learn_spring_framework.dependency_injection.dependencies.DependencyTwo;
import com.neutrin.learn_spring_framework.dependency_injection.dependencies.DependencyOne;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;


@Component
public class DependentClassFieldInjection {

    @Autowired
    private DependencyOne dependencyOne;

    @Autowired
    private DependencyTwo dependencyTwo;

    @Override
    public String toString() {
        return " dependency one" + this.dependencyOne + " dependency two becomes" + dependencyTwo;
    }
}
