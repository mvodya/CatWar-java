package com.gentelmen.catwar.objects.entity;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.VertexAttributes;
import com.badlogic.gdx.graphics.g3d.Material;
import com.badlogic.gdx.graphics.g3d.ModelInstance;
import com.badlogic.gdx.graphics.g3d.attributes.ColorAttribute;
import com.badlogic.gdx.graphics.g3d.utils.ModelBuilder;
import com.badlogic.gdx.math.Vector3;
import com.gentelmen.catwar.screens.GameScreen;

public class Triship extends Entity {
    protected Vector3 controlDirection;
    protected float speed;

    public Triship(GameScreen gameScreen, float health, float speed) {
        super(gameScreen, health);
        controlDirection = new Vector3();
        this.speed = speed;
    }

    @Override
    public boolean tick(float delta) {
        Vector3 position = getPosition();
        controlDirection = controlDirection.nor().scl(delta * speed);
        position.add(controlDirection);
        instance.transform.setToTranslation(position);

        controlDirection = new Vector3(0, 0, 0);
        return super.tick(delta);
    }

    @Override
    public void dispose() {
        super.dispose();
    }

    @Override
    public void setup() {
        ModelBuilder modelBuilder = new ModelBuilder();
        model = modelBuilder.createBox(1f, 1f, 1f,
                new Material(ColorAttribute.createDiffuse(new Color(0.29f, 0.25f, 0.92f, 1))),
                VertexAttributes.Usage.Position | VertexAttributes.Usage.Normal);
        instance = new ModelInstance(model);
        instance.transform.setToTranslation(10, 8, 10);
    }
}
