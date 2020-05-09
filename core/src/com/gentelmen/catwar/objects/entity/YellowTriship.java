package com.gentelmen.catwar.objects.entity;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.math.Vector3;
import com.gentelmen.catwar.screens.GameScreen;

public class YellowTriship extends Triship {
    public YellowTriship(GameScreen gameScreen, Vector3 spawnPosition) {
        super(gameScreen, spawnPosition, 2f, 10f, new Color(0.8f, 0.7f, 0.2f, 1f), true);
    }

    @Override
    public boolean tick(float delta) {
        fire();
        return super.tick(delta);
    }

    @Override
    protected void death() {
        gameScreen.player.addScore(50);
        kill();
    }
}
