package com.gentelmen.catwar.objects.bonus;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.math.Vector3;
import com.gentelmen.catwar.GameConfig;
import com.gentelmen.catwar.objects.GameObject;
import com.gentelmen.catwar.objects.entity.Player;
import com.gentelmen.catwar.objects.fx.BoomFX;
import com.gentelmen.catwar.screens.GameScreen;

public class Bonus extends GameObject {

    float lifetime = 0f;

    public Bonus(GameScreen gameScreen, Vector3 spawnPosition) {
        super(gameScreen);
        instance.transform.setTranslation(spawnPosition);
    }

    @Override
    public boolean tick(float delta) {
        // Контроль времени жизни бонуса
        lifetime += delta;
        if (lifetime > GameConfig.bonusLifeTime) {
            BoomFX boomFX = new BoomFX(gameScreen, getPosition(), getRotation(), Color.CORAL);
            gameScreen.gameObjects.add(boomFX);
            kill();
        }
        return super.tick(delta);
    }

    public void apply(){
    }

    @Override
    public void collision(GameObject other) {
        if (other instanceof Player) {
            apply();
            kill();
        }
        super.collision(other);
    }

    @Override
    public float getColliderRadius() {
        return super.getColliderRadius();
    }

}
