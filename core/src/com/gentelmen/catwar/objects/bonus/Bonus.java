package com.gentelmen.catwar.objects.bonus;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.math.Vector3;
import com.gentelmen.catwar.GameConfig;
import com.gentelmen.catwar.objects.GameObject;
import com.gentelmen.catwar.objects.entity.Player;
import com.gentelmen.catwar.objects.fx.BoomFX;
import com.gentelmen.catwar.screens.GameScreen;

/**
 * Класс бонусов и не очень
 */
public class Bonus extends GameObject {
    // Время жизни бонуса
    float lifetime = 0f;

    // Конструктоп бонусов
    public Bonus(GameScreen gameScreen, Vector3 spawnPosition) {
        super(gameScreen);
        instance.transform.setTranslation(spawnPosition);
    }

    @Override
    public boolean tick(float delta) {
        // Контроль времени жизни бонуса
        lifetime += delta;
        if (lifetime > GameConfig.bonusLifeTime) {
            // Взрыв бонуса при столкновении
            BoomFX boomFX = new BoomFX(gameScreen, getPosition(), getRotation(), Color.CORAL);
            gameScreen.gameObjects.add(boomFX);
            // И уничтожение
            destroy();
            kill();
        }
        return super.tick(delta);
    }

    public void apply() {}

    public void destroy() {}

    // Событие коллизии
    @Override
    public void collision(GameObject other) {
        if (other instanceof Player) {
            apply();
            destroy();
            kill();
        }
        super.collision(other);
    }

    // Коллизия объекта
    @Override
    public float getColliderRadius() {
        return super.getColliderRadius();
    }


}
