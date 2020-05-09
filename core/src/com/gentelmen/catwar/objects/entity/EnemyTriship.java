package com.gentelmen.catwar.objects.entity;

import com.badlogic.gdx.math.Vector3;
import com.gentelmen.catwar.GameConfig;
import com.gentelmen.catwar.screens.GameScreen;

public class EnemyTriship extends Triship {

    public EnemyTriship(GameScreen gameScreen, Vector3 spawnPosition){
        super(gameScreen, spawnPosition, GameConfig.enemyTrishipHealth, GameConfig.enemyTrishipSpeed, GameConfig.enemyColor, true);
    }

    @Override
    protected void death() {
        gameScreen.player.addScore(50);
        kill();
    }
}
