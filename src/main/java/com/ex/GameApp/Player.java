package com.ex.GameApp;

public class Player implements Cloneable {
    private String name;
    private int health;
    private int experience;

    public Player(String name, int health, int experience) {
        this.name = name;
        this.health = health;
        this.experience = experience;
    }

    // Getters and setters
    public void takeDamage(int damage) {
        health -= damage;
    }

    public void gainExperience(int exp) {
        experience += exp;
    }

    @Override
    protected Player clone() {
        try {
            return (Player) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException("Clone not supported", e);
        }
    }

    @Override
    public String toString() {
        return "Player{" + "name='" + name + '\'' +
                ", health=" + health +
                ", experience=" + experience + '}';
    }
}
