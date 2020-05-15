package com.gentelmen.catwar.screens;

import com.badlogic.gdx.Application;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.ScreenAdapter;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.*;
import com.badlogic.gdx.math.Vector3;
import com.gentelmen.catwar.CatWarGame;
import com.gentelmen.catwar.GameConfig;

/**
 * Отображение главного меню игры
 */
public class MenuScreen extends ScreenAdapter {

    private CatWarGame game;
    private SpriteBatch batch;
    private OrthographicCamera camera;
    TextureRegion backgroundTextureRegion;

    private BitmapFont standartFont;
    private CharSequence version;
    private CharSequence commit;
    private Texture backGroundTexture_1;
    private Texture backGroundTexture_2;
    private Texture startTexture;
    private Texture settingsTexture;
    private Texture aboutTexture;
    private Texture exitTexture;
    private Sprite backGroundSprite;
    private Sprite startSprite;
    private Sprite settingsSprite;
    private Sprite aboutSprite;
    private Sprite exitSprite;

    Vector3 temp = new Vector3();
    int srcy;
    public MenuScreen(CatWarGame game) {
        this.game = game;
        CatWarGame.gameScreen.soundManager.sound_menu0.play(0.2f, 1f, 0.4f);
        float width = Gdx.graphics.getWidth();
        float height= Gdx.graphics.getHeight();

        camera = new OrthographicCamera(width, height);
        camera.setToOrtho(false);
        batch = new SpriteBatch();

        standartFont = new BitmapFont(Gdx.files.internal("fonts/chava.fnt"), false);
        standartFont.getData().setScale(1);
        
        version = GameConfig.gameVersion;
        commit = GameConfig.gameGitInfo;

        // Инициализация текстур
        backGroundTexture_1 = new Texture(Gdx.files.internal("images/back.png"));
        backGroundTexture_1.setWrap(Texture.TextureWrap.Repeat, Texture.TextureWrap.ClampToEdge);
        backGroundTexture_2 = new Texture(Gdx.files.internal("images/back.png"));
        backGroundTexture_2.setWrap(Texture.TextureWrap.ClampToEdge, Texture.TextureWrap.Repeat);
        startTexture = new Texture(Gdx.files.internal("images/start.png"));
        settingsTexture = new Texture(Gdx.files.internal("images/settings.png"));
        aboutTexture= new Texture(Gdx.files.internal("images/about.png"));
        exitTexture = new Texture(Gdx.files.internal("images/exit.png"));
        // Инициализация спрайтов
        backGroundSprite = new Sprite(backGroundTexture_1);
        startSprite = new Sprite(startTexture);
        settingsSprite = new Sprite(settingsTexture);
        aboutSprite = new Sprite(aboutTexture);
        exitSprite = new Sprite(exitTexture);

        backGroundSprite.setSize(width, height);
        backGroundSprite.setAlpha(0.2f);
        if (Gdx.app.getType() == Application.ApplicationType.Desktop) {
            // Размеры кнопок (desktop)
            startSprite.setSize(startSprite.getWidth() * (width / 2000f), startSprite.getHeight() * (width / 2000f));
            settingsSprite.setSize(settingsSprite.getWidth() * (width / 2000f), settingsSprite.getHeight() * (width / 2000f));
            aboutSprite.setSize(aboutSprite.getWidth() * (width / 2000f), aboutSprite.getHeight() * (width / 2000f));
            exitSprite.setSize(exitSprite.getWidth() * (width / 2000f), exitSprite.getHeight() * (width / 2000f));
            // Расположение кнопок (desktop)
            startSprite.setPosition((width / 2f - startSprite.getWidth() / 2f) , width / 4.1f);
            settingsSprite.setPosition((width / 2f - settingsSprite.getWidth() / 2f) , width / 5.5f);
            aboutSprite.setPosition((width / 2f - aboutSprite.getWidth() / 2f) , width / 8.5f);
            exitSprite.setPosition((width / 2f - exitSprite.getWidth() / 2f) , width / 18.5f);
        } else {
            // Размеры кнопок (web)
            startSprite.setSize(startSprite.getWidth() * (width / 3000f) - 35f, startSprite.getHeight() * (width / 3000f));
            settingsSprite.setSize(settingsSprite.getWidth() * (width / 3000f) - 35f, settingsSprite.getHeight() * (width / 3000f));
            aboutSprite.setSize(aboutSprite.getWidth() * (width / 3000f) - 35f, aboutSprite.getHeight() * (width / 3000f));
            // Расположение кнопок (web)
            startSprite.setPosition((width / 2f - startSprite.getWidth() / 2f) , width / 6.8f);
            settingsSprite.setPosition((width / 2f - settingsSprite.getWidth() / 2f) , width / 10f);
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
                game.setScreen(CatWarGame.gameScreen);
            }
            // Действие кнопки Settings
            if((touchX >= settingsSprite.getX()) && touchX <= (settingsSprite.getX() + settingsSprite.getWidth())
            && (touchY >= settingsSprite.getY()) && touchY <= (settingsSprite.getY() + settingsSprite.getHeight()) ) {
                game.setScreen(CatWarGame.settingsScreen);
            }
            // Действие кнопки About
            if((touchX >= aboutSprite.getX()) && touchX <= (aboutSprite.getX() + aboutSprite.getWidth())
            && (touchY >= aboutSprite.getY()) && touchY <= (aboutSprite.getY() + aboutSprite.getHeight()) ) {
                game.setScreen(CatWarGame.aboutScreen);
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
        batch.draw(backGroundTexture_1, 0, 0, 0, srcy, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
        batch.draw(backGroundTexture_2, 0, 0, 0, srcy, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
        srcy += 3;
        standartFont.draw(batch, version, Gdx.graphics.getWidth() - 50, 20, 0, 1, false);
        standartFont.draw(batch, commit, Gdx.graphics.getWidth() - 50, 40, 0, 1, false);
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
