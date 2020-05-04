package com.gentelmen.catwar.objects.entity;

import com.gentelmen.catwar.objects.GameObject;
import com.gentelmen.catwar.screens.GameScreen;

public class Entity extends GameObject {
    private float maxHealth;
    private float health;

    public Entity(GameScreen gameScreen, float health) {
        super(gameScreen);
        maxHealth = health;
        this.health = health;
    }

    public float getHealth() { return health; }
    public float getMaxHealth() { return maxHealth; }

    public void setHealth(float value) {
        health = value;
        if (this.health > maxHealth) health = maxHealth;
    }

    public boolean damage(float value) {
        health -= value;
        if (health < 0) {
            health = 0;
            return true;
        }
        return false;
    }

    public boolean heal(float value) {
        if (health == maxHealth) return false;
        health += value;
        if (health > maxHealth) health = maxHealth;
        return true;
    }
}
