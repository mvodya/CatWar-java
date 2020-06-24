package com.gentelmen.catwar.objects.entity;

import com.badlogic.gdx.graphics.g3d.Model;
import com.badlogic.gdx.graphics.g3d.ModelInstance;
import com.badlogic.gdx.graphics.g3d.utils.AnimationController;
import com.badlogic.gdx.graphics.g3d.utils.ModelBuilder;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Vector3;
import com.gentelmen.catwar.screens.GameScreen;

/**
 * Класс мегакотов
 */
public class Megacat extends Entity {
    AnimationController controller;
    // Голова мегакота
    MegacatHead head;

    // Координаты мегакота в мире
    Vector3 position;
    Vector3 controlDirection;
    boolean collideAttention = false;

    // Координаты мегакота по карте
    int x_pos;
    int z_pos;

    // Конструктор мегакота
    public Megacat(GameScreen gameScreen, Vector3 spawnPosition, int x_pos, int z_pos) {
        super(gameScreen, spawnPosition, 1f);

        this.x_pos = x_pos;
        this.z_pos = z_pos;

        position = getPosition();
        position.x = x_pos * 5;
        position.z = z_pos * 5;
        controlDirection = new Vector3(0, 0, 1);
    }

    Vector3 target() {
        return new Vector3(x_pos * 5, position.y, z_pos * 5);
    }

    // Игровая логика
    @Override
    public boolean tick(float delta) {
        controller.update(delta);

        Vector3 deltaPosition = target().sub(position);
        position.add(deltaPosition.cpy().nor().scl(delta));

        instance.transform.setToTranslation(position);
        instance.transform.rotate(Vector3.Z, controlDirection.cpy().nor().rotate(Vector3.Y, 180));

        if (deltaPosition.len() < 0.5f) {
            if (!collideAttention) {
                x_pos += MathUtils.round(controlDirection.x);
                z_pos += MathUtils.round(controlDirection.z);
            } else {
                controlDirection.rotate(Vector3.Y, 90);
                collideAttention = false;
            }
        }

        if (!gameScreen.gameMap.checkRoad(x_pos + MathUtils.round(controlDirection.x), z_pos + MathUtils.round(controlDirection.z))) {
            collideAttention = true;
        }

        return super.tick(delta);
    }

    // Создание инстанса
    @Override
    public void setup() {
        ModelBuilder modelBuilder = new ModelBuilder();
        model = gameScreen.assetManager.get("models/megacat.g3dj", Model.class);
        instance = new ModelInstance(model);
        instance.transform.rotate(Vector3.Y, 180);

        head = new MegacatHead(gameScreen, getPosition(), this);
        gameScreen.gameObjects.add(head);

        controller = new AnimationController(instance);
        controller.setAnimation("Take 001", -1, new AnimationController.AnimationListener() {
            @Override
            public void onEnd(AnimationController.AnimationDesc animation) {
            }

            @Override
            public void onLoop(AnimationController.AnimationDesc animation) {
            }
        });
    }

    @Override
    public void dispose() {
        //super.dispose();
    }

    // Коллизия объекта
    @Override
    public float getColliderRadius() { return 0f; }
}
