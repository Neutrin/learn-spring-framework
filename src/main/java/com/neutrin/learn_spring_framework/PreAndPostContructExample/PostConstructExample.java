package com.neutrin.learn_spring_framework.PreAndPostContructExample;

import com.neutrin.learn_spring_framework.bean_scopes.SingletonDependent;
import jakarta.annotation.PreDestroy;
import org.springframework.stereotype.Component;

@Component
public class PostConstructExample {

    private SingleTonDependency singletonDependent;

    private PrototypeDependency prototypeDependency;

    public PostConstructExample(SingleTonDependency singletonDependent,
                                PrototypeDependency prototypeDependency){
        this.singletonDependent = singletonDependent;
        this.prototypeDependency = prototypeDependency;

    }

    @PreDestroy
    public void destroyValue() {
        System.out.println(" singleton " + this.singletonDependent);
        System.out.println(" prototype "+ this.prototypeDependency);
    }

}
