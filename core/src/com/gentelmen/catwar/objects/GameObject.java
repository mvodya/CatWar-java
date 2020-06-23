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

/*
 * Главный класс всех игровых объектов. Реализует обновляемую логику (tick) с возможностью выгрузки (kill/dispose),
 * систему коллизий, хранение и возврат инстанса.
 */
public abstract class GameObject {
    // Определяем, не пора ли выгружать объект (возвращается в tick, изменяется в kill)
    private boolean alive = true;
    // Ссылка на игровое окно
    protected GameScreen gameScreen;
    // Модель
    protected Model model;
    // Инстанс
    protected ModelInstance instance;

    // Базовый конструктор объекта
    public GameObject(GameScreen gameScreen) {
        this.gameScreen = gameScreen;
        setup();
    }

    // Игровая логика
    public boolean tick(float delta) {
        // Возвращаем false, если объект пора выгружать
        return alive;
    }

    // Запрос на выгрузку объекта (уничтожение)
    public final void kill() { alive = false; }

    // То же, что и kill, но по-японски
    public final void harakiri() { kill(); }

    // Выгрузка
    public void dispose() {
        // Выгружает модель. Но это нужно далеко не везде (в т.ч. не нужно там, где используется AssetManager). В таком
        // случае нужно переопределить этот метод и не вызывать super
        model.dispose();
    }

    // Создание инстанса
    public void setup() {
        ModelBuilder modelBuilder = new ModelBuilder();
        model = modelBuilder.createBox(1f, 1f, 1f,
                new Material(ColorAttribute.createDiffuse(new Color(0.89f, 0.85f, 0.52f, 1))),
                VertexAttributes.Usage.Position | VertexAttributes.Usage.Normal);
        instance = new ModelInstance(model);
        instance.transform.setToTranslation(10, 10, 10);
    }

    // Возвращает инстанс
    public final ModelInstance getInstance() { return instance; }

    // Создает и возвращает позицию объекта
    public final Vector3 getPosition() {
        Vector3 position = new Vector3();
        instance.transform.getTranslation(position);
        return position;
    }

    // Создает и возвращает поворот объекта. Увы, но в виде загадочного кватериона
    public final Quaternion getRotation() {
        Quaternion rotation = new Quaternion();
        instance.transform.getRotation(rotation);
        return rotation;
    }

    // Коллизия объекта (в виде радиуса)
    public float getColliderRadius() {
        return 3f;
    }

    // Событие коллизии
    // переданный объект в аргументах это то, с чем произошло столкновение
    public void collision(GameObject other) { }
}
