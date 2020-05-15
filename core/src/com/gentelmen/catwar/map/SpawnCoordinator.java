package com.gentelmen.catwar.map;

import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Vector3;
import com.gentelmen.catwar.GameConfig;
import com.gentelmen.catwar.objects.GameObject;
import com.gentelmen.catwar.objects.entity.EnemyTriship;
import com.gentelmen.catwar.screens.GameScreen;

public class SpawnCoordinator {
    GameScreen gameScreen;
    Vector3 spawnPosition;
    public int trishipCount = 0;
    public SpawnCoordinator(GameScreen gameScreen) {
        this.gameScreen = gameScreen;
    }

    public void update() {
        if (trishipCount < 4 + (int)(gameScreen.gameTime / 25) && trishipCount < 25) {
            if (trishipCount < 3 || MathUtils.randomBoolean()) {
                float randPlaceX = MathUtils.random(20f,50f);
                float randPlaceZ = MathUtils.random(20f,50f);
                spawnPosition = new Vector3();
                Vector3 playerPosition = gameScreen.player.getPosition();
                spawnPosition.add(playerPosition).add(gameScreen.camera.direction.x*randPlaceX,0f,gameScreen.camera.direction.z*randPlaceZ);
                spawnPosition.y = GameConfig.gameHeight + 10f;
               if (MathUtils.randomBoolean()){
                       createEnemy();
               }
                //else {
                    /*if(playerPosition.dst(15f,10f, 15f) < 100){
                        spawnPosition.x = 15f;
                        spawnPosition.z = 15f;
                        createEnemy();
                        System.out.println(spawnPosition);
                    }
                    if(playerPosition.dst(60f,10f, 50f) < 100){
                        spawnPosition.x = 60f;
                        spawnPosition.z = 50f;
                        createEnemy();
                        System.out.println(spawnPosition);
                    }
                    if (playerPosition.dst(130f,10f, 55f) < 100){
                        spawnPosition.x = 130f;
                        spawnPosition.z = 55f;
                        createEnemy();
                        System.out.println(spawnPosition);
                    }
                    if (playerPosition.dst(130f,10f, 110f) < 100){
                        spawnPosition.x = 130f;
                        spawnPosition.z = 110f;
                        createEnemy();
                        System.out.println(spawnPosition);
                    }
                    if (playerPosition.dst(65f,10f, 150f) < 100){
                        spawnPosition.x = 65f;
                        spawnPosition.z = 150f;
                        createEnemy();
                        System.out.println(spawnPosition);
                    }
                    if (playerPosition.dst(20f,10f, 150f) < 100){
                        spawnPosition.x = 20f;
                        spawnPosition.z = 150f;
                        createEnemy();
                        System.out.println(spawnPosition);
                    }
                    if (playerPosition.dst(30f,10f, 95f) < 100){
                        spawnPosition.x = 30f;
                        spawnPosition.z = 95f;
                        createEnemy();
                        System.out.println(spawnPosition);
                    }
                }*/

            }
       }
   }

    private void createEnemy(){
        EnemyTriship enemyTriship = new EnemyTriship(gameScreen, spawnPosition);
        gameScreen.gameObjects.add(enemyTriship);
        trishipCount++;
    }

    public void killCounter(GameObject object) {
        if (object instanceof EnemyTriship) trishipCount--;
    }
}
