package com.gentelmen.catwar.objects.entity;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.VertexAttributes;
import com.badlogic.gdx.graphics.g3d.Material;
import com.badlogic.gdx.graphics.g3d.Model;
import com.badlogic.gdx.graphics.g3d.ModelInstance;
import com.badlogic.gdx.graphics.g3d.attributes.ColorAttribute;
import com.badlogic.gdx.graphics.g3d.model.Node;
import com.badlogic.gdx.graphics.g3d.utils.ModelBuilder;
import com.badlogic.gdx.math.Quaternion;
import com.badlogic.gdx.math.Vector3;
import com.gentelmen.catwar.GameConfig;
import com.gentelmen.catwar.objects.Bullet;
import com.gentelmen.catwar.objects.GameObject;
import com.gentelmen.catwar.screens.GameScreen;

public class Triship extends Entity {
    protected Vector3 controlDirection;
    protected float speed;

    private Vector3 velocity;
    private float friction;

    private float fireCooldown = GameConfig.bulletFireCooldown;
    private float fireCooldownState = 0f;

    private Color color;
    boolean enemyFire;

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

    protected void fire() {
        if (fireCooldownState > 0) return;
        //gameScreen.soundManager.sound_fire.play(0.1f, 0.5f, 2f);
        GameObject bullet = new Bullet(gameScreen, getPosition(), getRotation(), color, enemyFire);
        gameScreen.gameObjects.add(bullet);

        fireCooldownState = fireCooldown;
    }

    @Override
    public void dispose() {
        //super.dispose();
    }

    @Override
    public void setup() {
        ModelBuilder modelBuilder = new ModelBuilder();
        model = gameScreen.assetManager.get("models/triship.g3dj", Model.class);
        instance = new ModelInstance(model);
        //instance.transform.setToTranslation(10, 8, 10);
    }

    @Override
    public float getColliderRadius() {
        return 2f;
    }

    @Override
    public void collision(GameObject other) {
        super.collision(other);
        if (other instanceof Triship || other instanceof MegacatHead) {
            Vector3 addition = getPosition();
            Vector3 otherPosition = other.getPosition();

            addition.sub(otherPosition).nor();
            velocity.add(addition);
        }
    }
}
