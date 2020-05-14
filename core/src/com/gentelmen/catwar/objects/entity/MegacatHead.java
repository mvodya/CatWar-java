package com.gentelmen.catwar.objects.entity;

import com.badlogic.gdx.graphics.g3d.Model;
import com.badlogic.gdx.graphics.g3d.ModelInstance;
import com.badlogic.gdx.graphics.g3d.utils.ModelBuilder;
import com.badlogic.gdx.math.Vector3;
import com.gentelmen.catwar.screens.GameScreen;

public class MegacatHead extends Entity {

    Megacat body;

    float time = 0f;

    public MegacatHead(GameScreen gameScreen, Vector3 spawnPosition, Megacat body) {
        super(gameScreen, spawnPosition, 10f);
        this.body = body;
    }

    @Override
    public boolean tick(float delta) {
        time += delta;

        instance.transform.setToTranslation(body.getPosition());
        instance.transform.rotate(Vector3.Y, time * 100);

        return super.tick(delta);
    }

    @Override
    public void setup() {
        ModelBuilder modelBuilder = new ModelBuilder();
        model = gameScreen.assetManager.get("models/megacat_head.g3dj", Model.class);
        instance = new ModelInstance(model);
        instance.transform.rotate(Vector3.Y, 180);
    }

    @Override
    public float getColliderRadius() { return 1f; }
}
