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
 * Отображение главного меню игры
 */
public class MenuScreen extends ScreenAdapter {

    private CatWarGame game;
    private SpriteBatch batch;
    private OrthographicCamera camera;

    private Texture startTexture;
    private Texture settingsTexture;
    private Texture aboutTexture;
    private Texture exitTexture;
    private Sprite startSprite;
    private Sprite settingsSprite;
    private Sprite aboutSprite;
    private Sprite exitSprite;

    private static float BUTTON_SIZE = 2000f;

    Vector3 temp = new Vector3();

    public MenuScreen(CatWarGame game) {
        this.game = game;

        float width = Gdx.graphics.getWidth();
        float height= Gdx.graphics.getHeight();

        camera = new OrthographicCamera(width, height);
        camera.setToOrtho(false);
        batch = new SpriteBatch();

        // Инициализация текстур
        startTexture = new Texture(Gdx.files.internal("images/start.png"));
        settingsTexture = new Texture(Gdx.files.internal("images/settings.png"));
        aboutTexture= new Texture(Gdx.files.internal("images/about.png"));
        exitTexture = new Texture(Gdx.files.internal("images/exit.png"));
        // Инициализация спрайтов
        startSprite = new Sprite(startTexture);
        settingsSprite = new Sprite(settingsTexture);
        aboutSprite = new Sprite(aboutTexture);
        exitSprite = new Sprite(exitTexture);

        if (Gdx.app.getType() == Application.ApplicationType.Desktop) {
            // Размеры кнопок (desktop)
            startSprite.setSize(startSprite.getWidth() * (width / BUTTON_SIZE), startSprite.getHeight() * (width / BUTTON_SIZE));
            settingsSprite.setSize(settingsSprite.getWidth() * (width / BUTTON_SIZE), settingsSprite.getHeight() * (width / BUTTON_SIZE));
            aboutSprite.setSize(aboutSprite.getWidth() * (width / BUTTON_SIZE), aboutSprite.getHeight() * (width / BUTTON_SIZE));
            exitSprite.setSize(exitSprite.getWidth() * (width / BUTTON_SIZE), exitSprite.getHeight() * (width / BUTTON_SIZE));
            // Расположение кнопок (desktop)
            startSprite.setPosition((width / 2f - startSprite.getWidth() / 2f) , width / 4.1f);
            settingsSprite.setPosition((width / 2f - settingsSprite.getWidth() / 2f) , width / 5.5f);
            aboutSprite.setPosition((width / 2f - aboutSprite.getWidth() / 2f) , width / 8.5f);
            exitSprite.setPosition((width / 2f - exitSprite.getWidth() / 2f) , width / 18.5f);
        } else {
            // Размеры кнопок (web)
            startSprite.setSize(startSprite.getWidth() * (width / BUTTON_SIZE) - 35f, startSprite.getHeight() * (width / BUTTON_SIZE));
            settingsSprite.setSize(settingsSprite.getWidth() * (width / BUTTON_SIZE) - 35f, settingsSprite.getHeight() * (width / BUTTON_SIZE));
            aboutSprite.setSize(aboutSprite.getWidth() * (width / BUTTON_SIZE) - 35f, aboutSprite.getHeight() * (width / BUTTON_SIZE));
            // Расположение кнопок (web)
            startSprite.setPosition((width / 2f - startSprite.getWidth() / 2f) , width / 5.5f);
            settingsSprite.setPosition((width / 2f - settingsSprite.getWidth() / 2f) , width / 8.5f);
            aboutSprite.setPosition((width / 2f - aboutSprite.getWidth() / 2f) , width / 18.5f);
        }
    }

    public void touch() {
        if(Gdx.input.justTouched()) {
            temp.set(Gdx.input.getX(), Gdx.input.getY(), 0);
            camera.unproject(temp);
            float touchX = temp.x;
            float touchY = temp.y;
            // Действие кнопки Start
            if((touchX >= startSprite.getX()) && touchX <= (startSprite.getX() + startSprite.getWidth())
            && (touchY >= startSprite.getY()) && touchY <= (startSprite.getY() + startSprite.getHeight()) ) {
                game.setScreen(new GameScreen(game));
            }
            // Действие кнопки Settings
            if((touchX >= settingsSprite.getX()) && touchX <= (settingsSprite.getX() + settingsSprite.getWidth())
            && (touchY >= settingsSprite.getY()) && touchY <= (settingsSprite.getY() + settingsSprite.getHeight()) ) {
                game.setScreen(new SettingsScreen(game));
            }
            // Действие кнопки About
            if((touchX >= aboutSprite.getX()) && touchX <= (aboutSprite.getX() + aboutSprite.getWidth())
            && (touchY >= aboutSprite.getY()) && touchY <= (aboutSprite.getY() + aboutSprite.getHeight()) ) {
                game.setScreen(new AboutScreen(game));
            }
            // Действие кнопки Exit
            if((touchX >= exitSprite.getX()) && touchX <= (exitSprite.getX() + exitSprite.getWidth())
            && (touchY >= exitSprite.getY()) && touchY <= (exitSprite.getY() + exitSprite.getHeight()) ) {
                Gdx.app.exit();
            }
        }
    }

    @Override
    public void show() {

    }

    @Override
    public void render(float delta) {
        Gdx.gl.glViewport(0, 0, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT | GL20.GL_DEPTH_BUFFER_BIT);
        batch.setProjectionMatrix(camera.combined);
        batch.begin();
        startSprite.draw(batch);
        settingsSprite.draw(batch);
        aboutSprite.draw(batch);
        if (Gdx.app.getType() == Application.ApplicationType.Desktop) {
            exitSprite.draw(batch);
        }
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
        startTexture.dispose();
        settingsTexture.dispose();
        aboutTexture.dispose();
        exitTexture.dispose();
        batch.dispose();
    }
}
