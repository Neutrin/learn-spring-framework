package com.neutrin.learn_spring_framework.PreAndPostContructExample;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class DependentClass {

    private SetterDependency setterDependency;
    @Autowired
    private FieldDependency fieldDependency;
    private ConstructorDependency constructorDependency;

    public DependentClass(ConstructorDependency constructorDependency) {
        this.constructorDependency = constructorDependency;
        System.out.println(" inside constructor the value of setter becomes " + this.setterDependency);
        System.out.println(" inside constructor the value of field becomes" + this.fieldDependency);
        System.out.println(" inside the constructor the dependency becomes" + this.constructorDependency);
    }

    @Autowired
    public void setSetterDependency(SetterDependency setterDependency) {
        this.setterDependency = setterDependency;
    }

    @PostConstruct
    public void intialize() {
        System.out.println(" constructor dependency becomes " + this.constructorDependency);
        System.out.println(" setter dependency becomes " + this.setterDependency);
        System.out.println(" field dependency becomes " + this.fieldDependency);
    }

}
