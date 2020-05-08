package com.gentelmen.catwar.objects;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.VertexAttributes;
import com.badlogic.gdx.graphics.g3d.Material;
import com.badlogic.gdx.graphics.g3d.Model;
import com.badlogic.gdx.graphics.g3d.ModelInstance;
import com.badlogic.gdx.graphics.g3d.attributes.ColorAttribute;
import com.badlogic.gdx.graphics.g3d.utils.ModelBuilder;
import com.badlogic.gdx.math.Quaternion;
import com.badlogic.gdx.math.Vector3;
import com.gentelmen.catwar.screens.GameScreen;

public class GameObject {
    private boolean alive = true;
    protected GameScreen gameScreen;
    protected Model model;
    protected ModelInstance instance;

    public GameObject(GameScreen gameScreen) {
        this.gameScreen = gameScreen;
        setup();
    }

    public boolean tick(float delta) {
        return alive;
    }

    public final void kill() { alive = false; }

    public void dispose() {
        model.dispose();
    }

    public void setup() {
        ModelBuilder modelBuilder = new ModelBuilder();
        model = modelBuilder.createBox(3f, 3f, 3f,
                new Material(ColorAttribute.createDiffuse(new Color(0.89f, 0.85f, 0.52f, 1))),
                VertexAttributes.Usage.Position | VertexAttributes.Usage.Normal);
        instance = new ModelInstance(model);
        instance.transform.setToTranslation(10, 10, 10);
    }

    public final ModelInstance getInstance() { return instance; }

    public final Vector3 getPosition() {
        Vector3 position = new Vector3();
        instance.transform.getTranslation(position);
        return position;
    }

    public final Quaternion getRotation() {
        Quaternion rotation = new Quaternion();
        instance.transform.getRotation(rotation);
        return rotation;
    }

    public float getColliderRadius() {
        return 10f;
    }

    public void collision(GameObject other) {
        System.out.println(this + " /// " + other);
    }
}
