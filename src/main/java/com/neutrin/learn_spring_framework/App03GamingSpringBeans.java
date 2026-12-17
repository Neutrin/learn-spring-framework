package com.neutrin.learn_spring_framework;

import com.neutrin.learn_spring_framework.game.GameRunner;
import com.neutrin.learn_spring_framework.game.GamingConsole;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;


@Configuration
@ComponentScan("com.neutrin.learn_spring_framework.game")
public class App03GamingSpringBeans {
    public static void main(String[] args) {
        try(var context =
                    new AnnotationConfigApplicationContext
                            (App03GamingSpringBeans.class)) {
          //  context.getBean(GamingConsole.class).up();
            context.getBean(GameRunner.class).run();
        }

    }

}
