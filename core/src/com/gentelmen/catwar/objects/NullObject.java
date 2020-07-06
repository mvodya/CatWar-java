package com.gentelmen.catwar.objects;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.VertexAttributes;
import com.badlogic.gdx.graphics.g3d.Material;
import com.badlogic.gdx.graphics.g3d.ModelInstance;
import com.badlogic.gdx.graphics.g3d.attributes.ColorAttribute;
import com.badlogic.gdx.graphics.g3d.utils.ModelBuilder;
import com.badlogic.gdx.math.Vector3;
import com.gentelmen.catwar.screens.GameScreen;

/**
 * Простой невидимый объект для коллизий на карте
 */
public class NullObject extends GameObject {
    // Радиус коллизии
    private float collisionRadius;
    // Место расположения
    private Vector3 position;

    // Конструктор
    public NullObject(GameScreen gameScreen, float radius, Vector3 position) {
        super(gameScreen);
        collisionRadius = radius;
        instance.transform.setToTranslation(position);
        System.out.println(position);
    }

    // Пустая выгрузка (не нужна)
    public void dispose() { }

    // Создание инстанса
    public void setup() {
        ModelBuilder modelBuilder = new ModelBuilder();
        model = modelBuilder.createBox(0f, 0f, 0f,
                new Material(ColorAttribute.createDiffuse(new Color(0f, 0f, 0f, 0))),
                VertexAttributes.Usage.Position | VertexAttributes.Usage.Normal);
        instance = new ModelInstance(model);
    }

    // Коллизия объекта (в виде радиуса)
    public float getColliderRadius() {
        return collisionRadius;
    }
}
