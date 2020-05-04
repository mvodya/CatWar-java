package com.gentelmen.catwar.ui;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.gentelmen.catwar.map.GameMap;
import com.gentelmen.catwar.screens.GameScreen;

public abstract class UI {
    protected SpriteBatch batch;
    protected GameScreen gameScreen;
    protected GameMap gameMap;

    public void setup(GameScreen gameScreen, GameMap gameMap) {
        batch = new SpriteBatch();
        this.gameScreen = gameScreen;
        this.gameMap = gameMap;
    }

    public void render(float delta) {
        batch.begin();
        draw(delta);
        batch.end();
    }

    public void draw(float delta) {}

    public void resize(int width, int height) {
        batch.getProjectionMatrix().setToOrtho2D(0, 0, width, height);
    }
}
