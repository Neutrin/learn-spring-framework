package com.neutrin.learn_spring_framework;

import com.neutrin.learn_spring_framework.game.GameRunner;
import com.neutrin.learn_spring_framework.game.PacmanGame;

public class App01GamingBasicJava {

    public static void main(String []args){
      //  var game = new MarioGame();
       var game = new PacmanGame();
      //  var game = new ContraGame();
        var gameRunner = new GameRunner(game);


        gameRunner.run();
    }
}
