package com.gentelmen.catwar.objects.bonus;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g3d.attributes.ColorAttribute;
import com.badlogic.gdx.math.Vector3;
import com.gentelmen.catwar.GameConfig;
import com.gentelmen.catwar.objects.fx.BoomFX;
import com.gentelmen.catwar.screens.GameScreen;

public class Bomb extends Bonus {

    public Bomb(GameScreen gameScreen, Vector3 spawnPosition) {
        super(gameScreen, spawnPosition);
        instance.materials.get(0).set(ColorAttribute.createDiffuse(GameConfig.enemyColor));
    }

    @Override
    public void apply() {
        gameScreen.player.damage(2f);
        BoomFX boomFX = new BoomFX(gameScreen, getPosition(), getRotation(), Color.CORAL);
        gameScreen.gameObjects.add(boomFX);
    }

    @Override
    public float getColliderRadius() {
        return 1f;
    }
}
