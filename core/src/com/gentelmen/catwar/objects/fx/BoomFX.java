package com.gentelmen.catwar.objects.fx;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Quaternion;
import com.badlogic.gdx.math.Vector3;
import com.gentelmen.catwar.screens.GameScreen;

public class BoomFX extends FX{

    public BoomFX(GameScreen gameScreen, Vector3 spawnPosition, Quaternion rotation, Color color) {
        super(gameScreen);
        for (float i = -1.5f; i < 0.8f; i+=0.1) {
            for (float j = -1.5f; j < 1f; j+=0.2) {
                BoomDerbitFX derbit = new BoomDerbitFX(gameScreen,
                        // Положение каждого кубика
                        new Vector3 (spawnPosition.x + MathUtils.random(-0.2f, 0.2f),
                                     spawnPosition.y + MathUtils.random(-0.2f, 0.2f),
                                     spawnPosition.z + MathUtils.random(-0.2f, 0.2f)),
                        // Изменяет направления волны
                        rotation.setFromAxis(new Vector3(1,0,0), -90),
                        color.cpy(),
                        MathUtils.random(i-0.2f, i + 0.2f), MathUtils.random(j - 0.2f, j + 0.2f));
                gameScreen.gameObjects.add(derbit);
            }
        }
        harakiri();
    }
}
