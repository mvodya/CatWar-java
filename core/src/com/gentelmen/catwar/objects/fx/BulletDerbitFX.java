package com.gentelmen.catwar.objects.fx;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.VertexAttributes;
import com.badlogic.gdx.graphics.g3d.Material;
import com.badlogic.gdx.graphics.g3d.ModelInstance;
import com.badlogic.gdx.graphics.g3d.attributes.ColorAttribute;
import com.badlogic.gdx.graphics.g3d.utils.ModelBuilder;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Quaternion;
import com.badlogic.gdx.math.Vector3;
import com.gentelmen.catwar.GameConfig;
import com.gentelmen.catwar.screens.GameScreen;

public class BulletDerbitFX extends FX {

    float lifetime = 0f;
    float lifetimeDuration = 0.5f;
    Vector3 direction;
    float up, left;

    public BulletDerbitFX(GameScreen gameScreen, Vector3 position, Quaternion rotation, Color color, float up, float left) {
        super(gameScreen);
        instance.transform.setToTranslation(position);
        instance.transform.rotate(rotation);
        instance.materials.get(0).set(ColorAttribute.createDiffuse(color));
        this.up = up;
        this.left = left;
        direction = new Vector3(up, left, 0.5f);
        direction.nor();
        direction.mul(getRotation());
        direction.scl(0.3f);
        lifetimeDuration += MathUtils.random(0f, 0.5f);
    }

    @Override
    public void setup() {
        ModelBuilder modelBuilder = new ModelBuilder();
        model = modelBuilder.createBox(0.2f, 0.2f, 0.2f,
                new Material(ColorAttribute.createDiffuse(new Color(0.89f, 0.85f, 0.52f, 1))),
                VertexAttributes.Usage.Position | VertexAttributes.Usage.Normal);
        instance = new ModelInstance(model);
    }

    @Override
    public boolean tick(float delta) {
        Vector3 position = getPosition();
        position.add(direction);

        instance.transform.setTranslation(position);

        lifetime += delta;
        if (lifetime > lifetimeDuration) kill();
        return super.tick(delta);
    }

}
