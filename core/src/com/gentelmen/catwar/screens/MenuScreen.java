package com.gentelmen.catwar.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.ScreenAdapter;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.GlyphLayout;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.gentelmen.catwar.CatWarGame;

/**
 * Отображение главного меню игры
 */
public class MenuScreen extends ScreenAdapter {

    private CatWarGame game;
    private SpriteBatch batch;

    BitmapFont standartFont;

    CharSequence textPlay;

    private GameScreen gameScreen;

    public MenuScreen(CatWarGame game) {
        this.game = game;

        batch = new SpriteBatch();
        standartFont = new BitmapFont(Gdx.files.internal("fonts/chava.fnt"), false);
        standartFont.getData().setScale(4);

        textPlay = "PLAY";
    }

    @Override
    public void show() {

    }

    @Override
    public void render(float delta) {
        Gdx.gl.glViewport(0, 0, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT | GL20.GL_DEPTH_BUFFER_BIT);

        batch.begin();
        standartFont.draw(batch, textPlay, Gdx.graphics.getWidth() / 2f, Gdx.graphics.getHeight() / 2f, 0, 1, false);
        batch.end();
    }

    @Override
    public void resize(int width, int height) {
        batch.getProjectionMatrix().setToOrtho2D(0, 0, width, height);
    }

    @Override
    public void pause() {

    }

    @Override
    public void resume() {

    }

    @Override
    public void hide() {

    }

    @Override
    public void dispose() {

    }
}
