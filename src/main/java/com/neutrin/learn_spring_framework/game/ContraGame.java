package com.neutrin.learn_spring_framework.game;

public class ContraGame implements GamingConsole {
    public void up() {
        System.out.println("up");
    }

    public void down() {
        System.out.println(" down");
    }

    public void left() {
        System.out.println(" Go back");
    }

    public void right() {
        System.out.println("shoot the bullet");
    }
}
