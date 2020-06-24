package com.gentelmen.catwar.map;

import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Vector3;
import com.gentelmen.catwar.GameConfig;
import com.gentelmen.catwar.objects.GameObject;
import com.gentelmen.catwar.objects.bonus.Bomb;
import com.gentelmen.catwar.objects.bonus.HealthBonus;
import com.gentelmen.catwar.objects.entity.EnemyTriship;
import com.gentelmen.catwar.objects.entity.Megacat;
import com.gentelmen.catwar.screens.GameScreen;

public class SpawnCoordinator {
    GameScreen gameScreen;
    Vector3 spawnPosition;
    Vector3 spawnPositionMegacat[];
    Vector3 spawnPositionTriship[];
    public int trishipCount = 0;
    public int megacatCount = 0;
    public int lvl = 0;

    public int megacatKillCount = 0;
    public int trishipKillCount = 0;

    public SpawnCoordinator(GameScreen gameScreen) {
        this.gameScreen = gameScreen;
        switch (GameConfig.difficulty){
            case 0:
                lvl = 3;
                break;
            case 2:
                lvl = 7;
                break;
            default:
                lvl = 5;
                break;
        }
    }

    public void update() {
        spawnPositionMegacat = new Vector3[5];
        spawnPositionTriship = new Vector3[5];
        spawnPositionMegacat[0] = new Vector3(3f,0f,3f);
        spawnPositionMegacat[1]= new Vector3(12f,0f,14f);
        spawnPositionMegacat[2]= new Vector3(10f,0f,41f);
        spawnPositionMegacat[3]= new Vector3(38f,0f,10f);
        spawnPositionMegacat[4]= new Vector3(40f,0f,38f);
        spawnPositionTriship[0]= new Vector3(130f,10f, 110f);
        spawnPositionTriship[1]= new Vector3(65f,10f, 150f);
        spawnPositionTriship[2]= new Vector3(20f,10f, 150f);
        spawnPositionTriship[3]= new Vector3(30f,10f, 95f);
        spawnPositionTriship[4]= new Vector3(130f,10f, 110f);
        Vector3 playerPosition = gameScreen.player.getPosition();
        spawnPosition = new Vector3();

        if (trishipCount < lvl + (int)(gameScreen.gameTime / (125/lvl) ) && trishipCount < lvl*5) {
            if (trishipCount < lvl - 2 || MathUtils.randomBoolean()) {
                float randPlaceX = MathUtils.random(20f,50f);
                float randPlaceZ = MathUtils.random(20f,50f);
                spawnPosition.add(playerPosition).add(gameScreen.camera.direction.x*randPlaceX,0f,gameScreen.camera.direction.z*randPlaceZ);
                spawnPosition.y = GameConfig.gameHeight + 10f;
               if (MathUtils.randomBoolean()){
                   createTrishipEnemy();
               } else {
                   spawnPosition = spawnPositionTriship[MathUtils.random(0,4)];
                   createTrishipEnemy();
               }
            }
       }
        if (megacatCount < (int)gameScreen.gameTime/(75/lvl) && (int)(gameScreen.gameTime % (75/lvl)) == 0 && megacatCount < lvl*3) {
            spawnPosition.y = 0f;
            spawnPosition.x = (float) MathUtils.random(3,45);
            spawnPosition.z = (float) MathUtils.random(3,45);
            if(gameScreen.gameMap.checkRoad((int)spawnPosition.x,(int)spawnPosition.z)){
                createMegacat();
            }
            else {
                spawnPosition = spawnPositionMegacat[MathUtils.random(0,4)];
                createMegacat();
            }
        }

        if((int)(gameScreen.gameTime % (30/lvl)) == 0){
            spawnPosition.y = GameConfig.gameHeight;
            spawnPosition.x = (float) MathUtils.random(3,45);
            spawnPosition.z = (float) MathUtils.random(3,45);
            if (MathUtils.random(1,3) == 1){
                HealthBonus healthBonus = new HealthBonus(gameScreen,spawnPosition);
                gameScreen.gameObjects.add(healthBonus);
            } else {
                Bomb bomb = new Bomb(gameScreen,spawnPosition);
                gameScreen.gameObjects.add(bomb);
            }
        }
   }

    private void createTrishipEnemy(){
        EnemyTriship enemyTriship = new EnemyTriship(gameScreen, spawnPosition);
        gameScreen.gameObjects.add(enemyTriship);
        trishipCount++;
    }

    private void createMegacat(){
        Megacat megacat = new Megacat(gameScreen, new Vector3(0f,2.5f,0f),(int)spawnPosition.x,(int)spawnPosition.z);
        gameScreen.gameObjects.add(megacat);
        megacatCount++;
    }

    public void killCounter(GameObject object) {
        if (object instanceof EnemyTriship) {
            trishipKillCount++;
            trishipCount--;
        }
        if (object instanceof Megacat) {
            megacatKillCount++;
            megacatCount--;
        }
    }

    // Обнуление при перезапуске уровня
    public void restart() {
        trishipCount = 0;
        megacatCount = 0;
        trishipKillCount = 0;
        megacatKillCount = 0;
    }
}
