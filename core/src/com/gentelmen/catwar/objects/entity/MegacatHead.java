package com.gentelmen.catwar.objects.entity;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g3d.Model;
import com.badlogic.gdx.graphics.g3d.ModelInstance;
import com.badlogic.gdx.graphics.g3d.utils.ModelBuilder;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Vector3;
import com.gentelmen.catwar.GameConfig;
import com.gentelmen.catwar.SoundManager;
import com.gentelmen.catwar.objects.Bullet;
import com.gentelmen.catwar.objects.GameObject;
import com.gentelmen.catwar.objects.bonus.HealthBonus;
import com.gentelmen.catwar.objects.fx.BoomFX;
import com.gentelmen.catwar.screens.GameScreen;

public class MegacatHead extends Entity {

    Megacat body;

    float timer = 3f;

    private float fireCooldown = GameConfig.bulletFireCooldown;
    private float fireCooldownState = 0f;

    private float fireState = 0f;
    private float fireTime = 2f;

    Vector3 controlDirection;
    Vector3 lastPlayerPos;
    Vector3 lastDirectionToPlayer;

    public MegacatHead(GameScreen gameScreen, Vector3 spawnPosition, Megacat body) {
        super(gameScreen, spawnPosition, 10f);
        this.body = body;
        lastPlayerPos = gameScreen.player.getPosition();
        controlDirection = new Vector3(0, 0, 0);

        lastPlayerPos = gameScreen.player.getPosition();
        lastDirectionToPlayer = lastPlayerPos.cpy();
        lastDirectionToPlayer.sub(getPosition());
    }

    @Override
    public boolean tick(float delta) {
        timer -= delta;

        if (timer < 0) {
            timer = 3f;
            logic();
        }

        if (fireState > 0f) {
            fireState -= delta;
            fire();
        }

        controlDirection.x = MathUtils.lerp(controlDirection.x, lastDirectionToPlayer.x, delta * 5f);
        controlDirection.z = MathUtils.lerp(controlDirection.z, lastDirectionToPlayer.z, delta * 5f);

        instance.transform.setToTranslation(body.getPosition());
        instance.transform.rotate(Vector3.Z, controlDirection.cpy().nor());

        if (fireCooldownState > 0) fireCooldownState -= delta;
        return super.tick(delta);
    }

    @Override
    public void setup() {
        ModelBuilder modelBuilder = new ModelBuilder();
        model = gameScreen.assetManager.get("models/megacat_head.g3dj", Model.class);
        instance = new ModelInstance(model);
        instance.transform.rotate(Vector3.Y, 180);
    }

    protected void logic() {
        lastPlayerPos = gameScreen.player.getPosition();
        lastDirectionToPlayer = lastPlayerPos.cpy();
        lastDirectionToPlayer.sub(getPosition());
        float distance = lastDirectionToPlayer.len();

        if (distance > 50f) {
            lastDirectionToPlayer = new Vector3(0, 0, 1);
        } else {
            lastDirectionToPlayer.nor();
            fireState = fireTime;
        }
    }

    protected void fire() {
        if (fireCooldownState > 0) return;

        Vector3 shotPos = getPosition().add(new Vector3(0, 4.8f, 0));

        GameObject bulletA = new Bullet(gameScreen, shotPos, getRotation(), GameConfig.enemyColor, true);
        gameScreen.gameObjects.add(bulletA);
        fireSound();

        fireCooldownState = fireCooldown;
    }

    @Override
    public float getColliderRadius() { return 4.8f; }

    @Override
    protected void death() {
        spawnDerbits();
        HealthBonus healthBonus;
        gameScreen.player.addScore(200 * (int)(gameScreen.gameTime / 30));
        Vector3 position = getPosition();
        position.y = GameConfig.gameHeight;
        gameScreen.player.addScore(50 * (int)(gameScreen.gameTime / 30) + 50);
        switch (GameConfig.difficulty){
            case 0:
                healthBonus = new HealthBonus(gameScreen, position);
                gameScreen.gameObjects.add(healthBonus);
                break;
            case 1:
                if(MathUtils.random(1,3) == 1){
                    healthBonus = new HealthBonus(gameScreen, position);
                    gameScreen.gameObjects.add(healthBonus);
                }
                break;
            case 2:
                int i = MathUtils.random(1,4);
                switch (i){
                    case 1:
                        healthBonus = new HealthBonus(gameScreen,position);
                        gameScreen.gameObjects.add(healthBonus);
                        break;
                }
                break;
        }
        body.harakiri();
        harakiri();
    }

    @Override
    public void dispose() {
        //super.dispose();
    }

    void spawnDerbits() {
        BoomFX boomFX = new BoomFX(gameScreen, getPosition().add(new Vector3(0, 5f, 0)), getRotation(), Color.CORAL);
        gameScreen.gameObjects.add(boomFX);
    }

    // Звук выстрела
    public void fireSound(){
        gameScreen.soundManager.Play(SoundManager.Sounds.SFX_CAT_FIRE, getPosition());
    }
}
