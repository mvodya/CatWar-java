package com.gentelmen.catwar.objects.fx;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.VertexAttributes;
import com.badlogic.gdx.graphics.g3d.Material;
import com.badlogic.gdx.graphics.g3d.ModelInstance;
import com.badlogic.gdx.graphics.g3d.attributes.ColorAttribute;
import com.badlogic.gdx.graphics.g3d.particles.values.GradientColorValue;
import com.badlogic.gdx.graphics.g3d.utils.ModelBuilder;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Quaternion;
import com.badlogic.gdx.math.Vector3;
import com.gentelmen.catwar.screens.GameScreen;

public class BoomDerbitFX extends FX{
    float lifetime = 0f;
    float lifetimeDuration = 0.5f;
    Vector3 direction;
    float up, left;
    float r = 2;

    public BoomDerbitFX(GameScreen gameScreen, Vector3 position, Quaternion rotation, Color color, float up, float left) {
        super(gameScreen);
        // Положение и угол взрва
        instance.transform.setToTranslation(position);
        instance.transform.rotate(rotation);
        instance.materials.get(0).set(ColorAttribute.createDiffuse(color));
        // Разброс
        this.up = up;
        this.left = left;
        direction = new Vector3(up, left, 0.5f);
        // Придает форму полукруга
        direction.nor();
        direction.mul(getRotation());
        // Размер взрыва
        direction.scl(0.115f);
        // Продолжительность
        lifetimeDuration += MathUtils.random(0f, 0.5f);
    }

    @Override
    public void setup() {
        float rand = + MathUtils.random(-0.1f, 0.2f );
        ModelBuilder modelBuilder = new ModelBuilder();
        model = modelBuilder.createBox(0.6f + rand, 0.6f + rand, 0.6f + rand,
                new Material(ColorAttribute.createDiffuse(new Color(55.89f, 2.85f, 0.52f, 1))),
                VertexAttributes.Usage.Position | VertexAttributes.Usage.Normal);
        instance = new ModelInstance(model);
    }

    @Override
    public boolean tick(float delta) {
        // Изменение координат частиц
        Vector3 position = getPosition();
        position.add(direction);
        instance.transform.setTranslation(position);
        // Смена цвета раз в 2 кадра
        if (r % 2 == 0) {
            instance.materials.get(0).set(ColorAttribute.createDiffuse(Color.YELLOW.r, Color.YELLOW.g - lifetimeDuration * lifetime * 1.5f + MathUtils.random(-0.2f, 0.2f), Color.YELLOW.b, Color.YELLOW.a));
            r++;
        }
        else r = 2;
        lifetime += delta;
        if (lifetime > lifetimeDuration) kill();
        return super.tick(delta);
    }
}
