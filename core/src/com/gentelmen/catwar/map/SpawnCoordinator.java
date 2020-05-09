package com.gentelmen.catwar.map;

import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Vector3;
import com.gentelmen.catwar.GameConfig;
import com.gentelmen.catwar.objects.GameObject;
import com.gentelmen.catwar.objects.entity.EnemyTriship;
import com.gentelmen.catwar.screens.GameScreen;

public class SpawnCoordinator {
    GameScreen gameScreen;

    public int trishipCount = 0;

    public SpawnCoordinator(GameScreen gameScreen) {
        this.gameScreen = gameScreen;
    }

    public void update() {
        if (trishipCount < 4 + (int)(gameScreen.gameTime / 25) && trishipCount < 25) {
            if (trishipCount < 3 || MathUtils.randomBoolean()) {
                Vector3 spawnPosition = new Vector3();
                Vector3 playerPosition = gameScreen.player.getPosition();
                Vector3 randomVector = new Vector3().setToRandomDirection();
                randomVector.scl(10f);
                spawnPosition.add(playerPosition).add(randomVector);
                spawnPosition.y = GameConfig.gameHeight + 10f;

                EnemyTriship enemyTriship = new EnemyTriship(gameScreen, spawnPosition);
                gameScreen.gameObjects.add(enemyTriship);
                trishipCount++;
            }
        }
    }

    public void killCounter(GameObject object) {
        if (object instanceof EnemyTriship) trishipCount--;
    }
}
