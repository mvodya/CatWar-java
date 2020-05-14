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
    //int randPlace;
    public SpawnCoordinator(GameScreen gameScreen) {
        this.gameScreen = gameScreen;
    }

    public void update() {
        if (trishipCount < 4 + (int)(gameScreen.gameTime / 25) && trishipCount < 25) {
            if (trishipCount < 3 || MathUtils.randomBoolean()) {
               // randPlace = MathUtils.random(0, 2);
                spawnPosition = new Vector3();
                Vector3 playerPosition = gameScreen.player.getPosition();
                Vector3 randomVector = new Vector3().setToRandomDirection();
                randomVector.scl(10f);
                spawnPosition.add(playerPosition).add(randomVector);
                spawnPosition.add(gameScreen.camera.direction.x*15f,0f,gameScreen.camera.direction.z*15f);
                spawnPosition.y = GameConfig.gameHeight + 10f;
                Vector3 dirToEnemy = new Vector3(spawnPosition.x-playerPosition.x,0f,spawnPosition.z-playerPosition.z);
               if (MathUtils.randomBoolean()){
                   if (dirToEnemy.dot(gameScreen.camera.direction) > 1) {
                       createEnemy();
                       System.out.println(spawnPosition + " " + dirToEnemy.dot(gameScreen.camera.direction));
                       // System.out.println((dirToPlayer.dot(gameScreen.camera.direction.x,gameScreen.camera.direction.z))/dirToPlayer.len2()*);
                    }
               } //else {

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
