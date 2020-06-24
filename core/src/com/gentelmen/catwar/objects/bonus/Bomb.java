package com.gentelmen.catwar.objects.bonus;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g3d.Model;
import com.badlogic.gdx.graphics.g3d.ModelInstance;
import com.badlogic.gdx.graphics.g3d.attributes.ColorAttribute;
import com.badlogic.gdx.graphics.g3d.utils.ModelBuilder;
import com.badlogic.gdx.math.Vector3;
import com.gentelmen.catwar.GameConfig;
import com.gentelmen.catwar.objects.fx.BoomFX;
import com.gentelmen.catwar.screens.GameScreen;

/**
 * Класс бомб
 */
public class Bomb extends Bonus {

    // Конструктор бомб
    public Bomb(GameScreen gameScreen, Vector3 spawnPosition) {
        super(gameScreen, spawnPosition);
        instance.materials.get(0).set(ColorAttribute.createDiffuse(GameConfig.bombColor));
    }

    // Обработка столкновения с игроком
    @Override
    public void apply() {
        gameScreen.player.damage(2f);
    }

    // Коллизия объекта
    @Override
    public float getColliderRadius() {
        return 1f;
    }

    // Выгрузка
    @Override
    public void dispose() {
        // Отключена, модель общая, выгружать не надо
        //super.dispose();
    }

    // Создание инстанса
    @Override
    public void setup() {
        ModelBuilder modelBuilder = new ModelBuilder();
        model = gameScreen.assetManager.get("models/bomb.g3dj", Model.class);
        instance = new ModelInstance(model);
    }

    @Override
    public void destroy() {
        BoomFX boomFX = new BoomFX(gameScreen, getPosition(), getRotation(), Color.CORAL);
        gameScreen.gameObjects.add(boomFX);
    }
}
