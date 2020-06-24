package com.gentelmen.catwar.objects.bonus;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g3d.Model;
import com.badlogic.gdx.graphics.g3d.ModelInstance;
import com.badlogic.gdx.graphics.g3d.attributes.ColorAttribute;
import com.badlogic.gdx.graphics.g3d.utils.ModelBuilder;
import com.badlogic.gdx.math.Vector3;
import com.gentelmen.catwar.GameConfig;
import com.gentelmen.catwar.screens.GameScreen;

/**
 * Класс хилок
 */
public class HealthBonus extends Bonus {
    // Конструктор хилки
    public HealthBonus(GameScreen gameScreen, Vector3 spawnPosition) {
        super(gameScreen, spawnPosition);
        instance.materials.get(0).set(ColorAttribute.createDiffuse(GameConfig.bonusColor));
    }

    // Обработка столкновения с игроком
    @Override
    public void apply() {
        gameScreen.player.heal(2f);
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
        model = gameScreen.assetManager.get("models/heal.g3dj", Model.class);
        instance = new ModelInstance(model);
    }
}
