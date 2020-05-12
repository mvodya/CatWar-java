package com.gentelmen.catwar.objects.bonus;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g3d.attributes.ColorAttribute;
import com.badlogic.gdx.math.Vector3;
import com.gentelmen.catwar.GameConfig;
import com.gentelmen.catwar.objects.GameObject;
import com.gentelmen.catwar.objects.entity.Entity;
import com.gentelmen.catwar.objects.entity.Player;
import com.gentelmen.catwar.screens.GameScreen;

public class HealthBonus extends Bonus {

    public HealthBonus(GameScreen gameScreen, Vector3 spawnPosition, Color color) {
        super(gameScreen, spawnPosition);
        instance.materials.get(0).set(ColorAttribute.createDiffuse(color));
    }

    @Override
    public void collision(GameObject other) {
        if (other instanceof Player) {
            ((Entity) other).heal(2f);
            kill();
        } else if (other instanceof Entity) {
            ((Player) other).heal(1f);
            kill();
        }
        super.collision(other);
    }

    @Override
    public float getColliderRadius() {
        return super.getColliderRadius();
    }
}
