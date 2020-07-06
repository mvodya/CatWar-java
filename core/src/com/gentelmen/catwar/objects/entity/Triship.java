package com.gentelmen.catwar.objects.entity;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g3d.Model;
import com.badlogic.gdx.graphics.g3d.ModelInstance;
import com.badlogic.gdx.graphics.g3d.attributes.ColorAttribute;
import com.badlogic.gdx.graphics.g3d.utils.ModelBuilder;
import com.badlogic.gdx.math.Vector3;
import com.gentelmen.catwar.GameConfig;
import com.gentelmen.catwar.objects.Bullet;
import com.gentelmen.catwar.objects.GameObject;
import com.gentelmen.catwar.objects.NullObject;
import com.gentelmen.catwar.screens.GameScreen;

/**
 * Треугольный корабль. Реализует иннерциальное движение, поворот, стрельбу. Используется для класса врага и
 * класса игрока. Поставляется без печенек.
 */
public class Triship extends Entity {
    // Вектор управления. Должен быть напрямую задан для указания направления движения
    // Направление зависит от направления камеры
    protected Vector3 controlDirection;
    // Скорость движения
    protected float speed;

    // Реальный вектор движения (с иннерцией!)
    private Vector3 velocity;
    // Ко-эф гашения инерции
    private float friction;

    // Кулдаун стрельбы
    private float fireCooldownState = 0f;
    // Количество сделанных выстрелов
    public int shotsCount = 0;

    // Цвет игрока
    private Color color;
    // Принадлежность врагам/друзьям
    private boolean enemyFire;

    // Конструктор корабля
    public Triship(GameScreen gameScreen, Vector3 spawnPosition, float health, float speed, Color color, boolean enemyFire) {
        super(gameScreen, spawnPosition, health);
        controlDirection = new Vector3();
        this.speed = speed;
        this.color = color;
        this.enemyFire = enemyFire;
        velocity = new Vector3(0, 0, 0);
        friction = GameConfig.shipFriction;
        instance.materials.get(0).set(ColorAttribute.createDiffuse(color));
    }

    // Игровая логика
    @Override
    public boolean tick(float delta) {
        Vector3 position = getPosition();
        float heightDelta = GameConfig.gameHeight - position.y;

        controlDirection = controlDirection.nor();

        velocity.add(controlDirection);
        velocity.y = heightDelta;
        velocity.scl(friction);
        velocity.clamp(0, speed);

        if (position.x < 0) velocity.add(new Vector3(2, 0, 0));
        if (position.z < 0) velocity.add(new Vector3(0, 0, 2));
        if (position.x > 245) velocity.add(new Vector3(-2, 0, 0));
        if (position.z > 245) velocity.add(new Vector3(0, 0, -2));

        position.add(velocity.cpy().scl(delta));
        instance.transform.setToTranslation(position);

        instance.transform.rotate(Vector3.Z, velocity.cpy().nor());

        controlDirection = new Vector3(0, 0, 0);

        if (fireCooldownState > 0) fireCooldownState -= delta;
        return super.tick(delta);
    }

    // Стрельба
    protected void fire() {
        if (fireCooldownState > 0) return;
        GameObject bullet = new Bullet(gameScreen, getPosition(), getRotation(), color, enemyFire);
        gameScreen.gameObjects.add(bullet);
        fireSound();
        shotsCount++;

        // Запускаем кулдаун
        fireCooldownState = GameConfig.bulletFireCooldown;
    }

    // Выгрузка
    @Override
    public void dispose() {
        // Отключена, модель общая, выгружать не надо
        //super.dispose();
    }

    // Создание инстанса
    @Override
    public void setup() {
        ModelBuilder modelBuilder = new ModelBuilder();
        model = gameScreen.assetManager.get("models/triship.g3dj", Model.class);
        instance = new ModelInstance(model);
    }

    // Коллизия объекта
    @Override
    public float getColliderRadius() {
        return 2f;
    }

    // Событие коллизии
    @Override
    public void collision(GameObject other) {
        super.collision(other);
        // Реализация эффекта магнита, при столкновении с кораблями или мегакэта
        if (other instanceof Triship || other instanceof MegacatHead || other instanceof NullObject) {
            Vector3 addition = getPosition();
            Vector3 otherPosition = other.getPosition();

            addition.sub(otherPosition).nor();
            velocity.add(addition);
        }
    }

    // Звук выстрела
    public void fireSound(){}
}
