package com.gentelmen.catwar.objects.entity;

import com.badlogic.gdx.math.Vector3;
import com.gentelmen.catwar.objects.GameObject;
import com.gentelmen.catwar.screens.GameScreen;

/*
 * Некий объект (сущность), имеющий жизни и принадлежность к врагам/друзьям.
 */
public abstract class Entity extends GameObject {
    // Максимальное кол-во жизней
    private float maxHealth;
    // Текущее кол-во жизней
    private float health;
    // Был ли вызван метод death? (такой подход нужен для анимаций)
    private boolean deathExecuted = false;

    // Конструктор существа
    public Entity(GameScreen gameScreen, Vector3 spawnPosition, float health) {
        super(gameScreen);
        instance.transform.setTranslation(spawnPosition);
        maxHealth = health;
        this.health = health;
    }

    // Игровая логика
    @Override
    public boolean tick(float delta) {
        if (health <= 0 && !deathExecuted) {
            death();
            deathExecuted = true;
        }
        return super.tick(delta);
    }

    // Возвращает текущее количество жизней
    public float getHealth() { return health; }

    // Возвращает максимальное количество жизней
    public float getMaxHealth() { return maxHealth; }

    // Хардовая установка жизней (с защитой от переполнения)
    public void setHealth(float value) {
        health = value;
        if (this.health > maxHealth) health = maxHealth;
    }

    // Нанесение урона
    public boolean damage(float value) {
        health -= value;
        if (health < 0) {
            health = 0;
            return true;
        }
        return false;
    }

    // Лечение
    public boolean heal(float value) {
        if (health == maxHealth) return false;
        health += value;
        if (health > maxHealth) health = maxHealth;
        return true;
    }

    // Вызывается один раз в случае смерти (такой подход нужен для анимаций)
    protected void death() {}

    // Возвращает принадлежность врагам/друзьям
    public boolean isEnemy() { return true; }
}
