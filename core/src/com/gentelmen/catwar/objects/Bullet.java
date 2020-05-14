package com.gentelmen.catwar.objects;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.VertexAttributes;
import com.badlogic.gdx.graphics.g3d.Material;
import com.badlogic.gdx.graphics.g3d.ModelInstance;
import com.badlogic.gdx.graphics.g3d.attributes.ColorAttribute;
import com.badlogic.gdx.graphics.g3d.utils.ModelBuilder;
import com.badlogic.gdx.math.Quaternion;
import com.badlogic.gdx.math.Vector3;
import com.gentelmen.catwar.GameConfig;
import com.gentelmen.catwar.objects.entity.Entity;
import com.gentelmen.catwar.objects.entity.Megacat;
import com.gentelmen.catwar.objects.entity.MegacatHead;
import com.gentelmen.catwar.objects.entity.Player;
import com.gentelmen.catwar.objects.fx.BulletDerbitFX;
import com.gentelmen.catwar.objects.fx.BulletFX;
import com.gentelmen.catwar.screens.GameScreen;

public class Bullet extends GameObject {

    boolean enemyFire;
    Color color;
    Vector3 direction;

    public Bullet(GameScreen gameScreen, Vector3 position, Quaternion rotation, Color color, boolean isEnemy) {
        super(gameScreen);
        instance.transform.setToTranslation(position);
        instance.transform.rotate(rotation);
        instance.materials.get(0).set(ColorAttribute.createDiffuse(color));
        this.color = color;
        enemyFire = isEnemy;
        direction = new Vector3(0, 0, GameConfig.bulletSpeed);
        direction.mul(getRotation());
    }

    float lifetime = 0f;

    @Override
    public boolean tick(float delta) {
        Vector3 position = getPosition();
        Quaternion rotation = getRotation();

        if (position.x < 0 || position.z < 0 || position.x > 245 || position.z > 245)  {
            float playerDistance = gameScreen.player.getPosition().sub(position).len();
            if (playerDistance < 50f) spawnDerbits();
            kill();
        }

        position.add(direction);
        instance.transform.setTranslation(position);

        lifetime += delta;
        if (lifetime > GameConfig.bulletLifetime) kill();
        return super.tick(delta);
    }

    @Override
    public void dispose() {
        super.dispose();
    }

    @Override
    public void setup() {
        ModelBuilder modelBuilder = new ModelBuilder();
        model = modelBuilder.createBox(0.3f, 0.3f, 1f,
                new Material(ColorAttribute.createDiffuse(new Color(0.89f, 0.85f, 0.52f, 1))),
                VertexAttributes.Usage.Position | VertexAttributes.Usage.Normal);
        instance = new ModelInstance(model);
    }

    @Override
    public float getColliderRadius() {
        return 1f;
    }

    @Override
    public void collision(GameObject other) {
        if (other instanceof Entity) {
            if (((Entity) other).isEnemy() && !enemyFire) {
                ((Entity) other).damage(1f);
                spawnDerbits();
                kill();
            } else if (other instanceof Player && enemyFire) {
                ((Player) other).damage(1f);
                spawnDerbits();
                kill();
            } else if (other instanceof MegacatHead && !enemyFire) {
                ((Entity) other).damage(1f);
                spawnDerbits();
                kill();
            }
        }
        if (other instanceof Bullet) {
            spawnDerbits();
            kill();
        }
        super.collision(other);
    }

    void spawnDerbits() {
        BulletFX bulletFX = new BulletFX(gameScreen, getPosition(), getRotation(), color.cpy());
        gameScreen.gameObjects.add(bulletFX);
    }
}
