package com.gentelmen.catwar.objects.entity;

import com.badlogic.gdx.graphics.g3d.Model;
import com.badlogic.gdx.graphics.g3d.ModelInstance;
import com.badlogic.gdx.graphics.g3d.model.Node;
import com.badlogic.gdx.graphics.g3d.utils.AnimationController;
import com.badlogic.gdx.graphics.g3d.utils.ModelBuilder;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Vector3;
import com.gentelmen.catwar.screens.GameScreen;

public class Megacat extends Entity {

    private Vector3 direction;
    AnimationController controller;

    MegacatHead head;

    public Megacat(GameScreen gameScreen, Vector3 spawnPosition) {
        super(gameScreen, spawnPosition, 10f);

        direction = new Vector3(0, 0, 1);
    }

    float time = 0f;

    @Override
    public boolean tick(float delta) {

        time += delta;

        //head.globalTransform.setToRotation(Vector3.Y, time * 100);


        //head.globalTransform.rotate(Vector3.Z, direction);

        //instance.transform.translate(direction.cpy().scl(delta));

        controller.update(delta);

        instance.transform.translate(new Vector3(0, 0, -delta));

        return super.tick(delta);
    }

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
    public float getColliderRadius() { return 0f; }
}
