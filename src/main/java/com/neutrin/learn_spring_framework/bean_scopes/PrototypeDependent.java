package com.neutrin.learn_spring_framework.bean_scopes;

import org.springframework.stereotype.Component;

@Component
public class PrototypeDependent {

    private PrototypeDependency prototypeDependencyOne;

    private PrototypeDependency prototypeDependencyTwo;

    public PrototypeDependent(PrototypeDependency prototypeDependencyOne,
                              PrototypeDependency prototypeDependencyTwo){
        this.prototypeDependencyOne = prototypeDependencyOne;
        this.prototypeDependencyTwo = prototypeDependencyTwo;
    }

    @Override
    public String toString() {
        return " prototype dependent class dependency one" + this.prototypeDependencyOne +
                " dependency two " + this.prototypeDependencyTwo;
    }
}
