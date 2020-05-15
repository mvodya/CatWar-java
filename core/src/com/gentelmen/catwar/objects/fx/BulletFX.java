package com.gentelmen.catwar.objects.fx;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.math.Quaternion;
import com.badlogic.gdx.math.Vector3;
import com.gentelmen.catwar.screens.GameScreen;

public class BulletFX extends FX {
    public BulletFX(GameScreen gameScreen, Vector3 spawnPosition, Quaternion rotation, Color color) {
        super(gameScreen);

        for (float i = -1; i < 1; i += 0.6) {
            for (float j = 0; j < 2; j += 1) {
                BulletDerbitFX derbit = new BulletDerbitFX(gameScreen, spawnPosition, rotation, color.cpy(), i, j);
                gameScreen.gameFXs.add(derbit);
            }
        }

        harakiri();
    }
}
