package com.gentelmen.catwar.objects.bonus;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g3d.attributes.ColorAttribute;
import com.badlogic.gdx.math.Vector3;
import com.gentelmen.catwar.screens.GameScreen;

public class Bomb extends Bonus {

    public Bomb(GameScreen gameScreen, Vector3 spawnPosition, Color color) {
        super(gameScreen, spawnPosition);
        instance.materials.get(0).set(ColorAttribute.createDiffuse(color));
    }

    @Override
    public void apply() {
        gameScreen.player.damage(gameScreen.player.getHealth() - 2);
    }
}
