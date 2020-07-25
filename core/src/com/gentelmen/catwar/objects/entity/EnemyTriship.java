package com.gentelmen.catwar.objects.entity;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Vector3;
import com.gentelmen.catwar.GameConfig;
import com.gentelmen.catwar.SoundManager;
import com.gentelmen.catwar.objects.bonus.Bomb;
import com.gentelmen.catwar.objects.bonus.HealthBonus;
import com.gentelmen.catwar.objects.fx.BoomFX;
import com.gentelmen.catwar.screens.GameScreen;

/**
 * Вражеский корабль
 */
public class EnemyTriship extends Triship {
    // Таймер
    float timer = 3f;

    int movementState = 0;
    // Позиция игрока
    Vector3 lastPlayerPos;
    // Направление к игроку
    Vector3 lastDirectionToPlayer;

    // Конструктор корабля
    public EnemyTriship(GameScreen gameScreen, Vector3 spawnPosition){
        super(gameScreen, spawnPosition, GameConfig.enemyTrishipHealth, GameConfig.enemyTrishipSpeed, GameConfig.enemyColor, true);
        lastPlayerPos = gameScreen.player.getPosition();
    }

    // Игровая логика
    @Override
    public boolean tick(float delta) {
        timer -= delta;

        if (timer < 0) {
            timer = 3f;
            logic();
        }

        // Направление движения и стрельба зависят от рандома
        switch (movementState) {
            case 0:
                controlDirection.x = MathUtils.sin(gameScreen.gameTime);
                controlDirection.z = MathUtils.cos(gameScreen.gameTime);
                break;
            case 1:
                controlDirection.x = MathUtils.cos(gameScreen.gameTime);
                controlDirection.z = MathUtils.sin(gameScreen.gameTime);
                break;
            case 2:
            case 3:
                controlDirection.x = lastDirectionToPlayer.x + MathUtils.cos(gameScreen.gameTime*2f) / 2f;
                controlDirection.z = lastDirectionToPlayer.z + MathUtils.sin(gameScreen.gameTime*2f) / 2f;
                break;
            case 4:
                controlDirection.x = lastDirectionToPlayer.x + MathUtils.cos(gameScreen.gameTime*2f) / 2f;
                controlDirection.z = lastDirectionToPlayer.z + MathUtils.sin(gameScreen.gameTime*2f) / 2f;
                fire();
                break;
            case 5:
            case 6:
                controlDirection.x = lastDirectionToPlayer.x + MathUtils.sin(gameScreen.gameTime*5f) / 3f;
                controlDirection.z = lastDirectionToPlayer.z + MathUtils.cos(gameScreen.gameTime*5f) / 3f;
                break;
            case 7:
                controlDirection.x = lastDirectionToPlayer.x + MathUtils.sin(gameScreen.gameTime*5f) / 3f;
                controlDirection.z = lastDirectionToPlayer.z + MathUtils.cos(gameScreen.gameTime*5f) / 3f;
                fire();
                break;

        }

        return super.tick(delta);
    }

    // Логика х2
    private void logic() {
        movementState = MathUtils.random(0, 7);
        lastPlayerPos = gameScreen.player.getPosition();
        lastDirectionToPlayer = lastPlayerPos.cpy();
        lastDirectionToPlayer.sub(getPosition()).nor();
    }

    // Смерть объекта
    @Override
    protected void death() {
        int i;
        spawnDerbits();
        Vector3 position = getPosition();
        position.y = GameConfig.gameHeight;
        gameScreen.player.addScore(50 * (int)(gameScreen.gameTime / 30) + 50);

        switch (GameConfig.difficulty){
            case 0:
                if(MathUtils.randomBoolean()){
                    HealthBonus healthBonus = new HealthBonus(gameScreen, position);
                    gameScreen.gameObjects.add(healthBonus);
                }
                break;
            case 1:
                i = MathUtils.random(1,20);
                if(i == 1 || i == 2 || i == 3 || i == 4 || i == 5){
                    HealthBonus healthBonus = new HealthBonus(gameScreen, position);
                    gameScreen.gameObjects.add(healthBonus);
                }
                if(i == 6 || i == 7){
                    Bomb bomb = new Bomb(gameScreen, position);
                    gameScreen.gameObjects.add(bomb);
                }
                if(MathUtils.randomBoolean()){
                    gameScreen.player.addScoreHealth(2);
                }
                break;
            case 2:
                i = MathUtils.random(1,4);
                switch (i){
                    case 1:
                        HealthBonus healthBonus = new HealthBonus(gameScreen,position);
                        gameScreen.gameObjects.add(healthBonus);
                        break;
                    case 2:
                        Bomb bomb = new Bomb(gameScreen,position);
                        gameScreen.gameObjects.add(bomb);
                        break;
                }
                if(MathUtils.randomBoolean()){
                    gameScreen.player.addScoreHealth(1);
                }
                break;
        }

        kill();
    }

    // Взрыв объекта
    void spawnDerbits() {
        BoomFX boomFX = new BoomFX(gameScreen, getPosition(), getRotation(), Color.CORAL);
        gameScreen.gameObjects.add(boomFX);
    }

    // Звук выстрела
    @Override
    public void fireSound() {
        gameScreen.soundManager.Play(SoundManager.Sounds.SFX_ENEMY_FIRE, getPosition());
    }
}
