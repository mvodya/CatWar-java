package com.gentelmen.catwar.screens;

import com.badlogic.gdx.Application;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.ScreenAdapter;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.GlyphLayout;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Vector3;
import com.gentelmen.catwar.CatWarGame;

/**
 * Отображение окна настроек игры
 */
public class SettingsScreen extends ScreenAdapter {

    private CatWarGame game;
    private SpriteBatch batch;
    private OrthographicCamera camera;

    private Texture backTexture;
    private Sprite backSprite;

    Vector3 temp = new Vector3();

    public SettingsScreen(CatWarGame game) {
        this.game = game;

        float width = Gdx.graphics.getWidth();
        float height= Gdx.graphics.getHeight();

        camera = new OrthographicCamera(width, height);
        camera.setToOrtho(false);
        batch = new SpriteBatch();

        backTexture = new Texture(Gdx.files.internal("images/back.png"));
        backSprite = new Sprite(backTexture);
        if (Gdx.app.getType() == Application.ApplicationType.Desktop) {
            backSprite.setSize(backSprite.getWidth() * (width / 4000f), backSprite.getHeight() * (width / 4000f));
            backSprite.setPosition(20, 20);
        } else {
            backSprite.setSize(backSprite.getWidth() * (width / 4000f) - 35f, backSprite.getHeight() * (width / 4000f));
            backSprite.setPosition(20, 20);
    }
}

    public void touch() {
        if(Gdx.input.justTouched()) {
            temp.set(Gdx.input.getX(), Gdx.input.getY(), 0);
            camera.unproject(temp);
            float touchX = temp.x;
            float touchY = temp.y;
            // Действие кнопки Back
            if((touchX >= backSprite.getX()) && touchX <= (backSprite.getX() + backSprite.getWidth())
            && (touchY >= backSprite.getY()) && touchY <= (backSprite.getY() + backSprite.getHeight()) ) {
                game.setScreen(CatWarGame.menuScreen);
            }
        }
    }

    @Override
    public void show() {

    }

    @Override
    public void render(float delta) {
        Gdx.gl.glViewport(0, 0, Gdx.graphics.getBackBufferWidth(), Gdx.graphics.getBackBufferHeight());
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT | GL20.GL_DEPTH_BUFFER_BIT);
        batch.setProjectionMatrix(camera.combined);
        batch.begin();
        backSprite.draw(batch);
        touch();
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
        backTexture.dispose();
        batch.dispose();
    }
}
