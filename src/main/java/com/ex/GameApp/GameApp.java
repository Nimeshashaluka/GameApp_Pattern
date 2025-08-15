package com.ex.GameApp;

public class GameApp {
    public static void main(String[] args) {
        Player original = new Player("Hero", 100, 0);
        System.out.println("Original: " + original);

        // Clone player
        Player clone1 = original.clone();
        clone1.takeDamage(20);
        clone1.gainExperience(50);

        Player clone2 = original.clone();
        clone2.takeDamage(50);
        clone2.gainExperience(100);

        System.out.println("After cloning:");
        System.out.println("Original: " + original);
        System.out.println("Clone1: " + clone1);
        System.out.println("Clone2: " + clone2);
    }
}
