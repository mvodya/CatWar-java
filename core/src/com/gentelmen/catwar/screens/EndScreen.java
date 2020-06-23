package com.gentelmen.catwar.screens;

import com.badlogic.gdx.*;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Vector3;
import com.gentelmen.catwar.CatWarGame;

public class EndScreen extends ScreenAdapter{

    private CatWarGame game;
    private SpriteBatch batch;
    private OrthographicCamera camera;

    private Texture backTexture;
    private Sprite backSprite;

    Vector3 temp = new Vector3();

    BitmapFont standartFont;
    CharSequence name, help_name;
    String nameString;

    public EndScreen(final CatWarGame game){
        this.game = game;

        float width = Gdx.graphics.getWidth();
        float height= Gdx.graphics.getHeight();

        camera = new OrthographicCamera(width, height);
        camera.setToOrtho(false);
        backSprite = new Sprite();
        batch = new SpriteBatch();

        //Шрифт надписи
        standartFont = new BitmapFont(Gdx.files.internal("fonts/chava.fnt"), false);
        standartFont.getData().setScale(1f);
    }

    // Обработка нажатий
    public void touch() {
        if (Gdx.input.isKeyJustPressed(Input.Keys.ENTER)){
            System.out.println(nameString);
            game.setScreen(CatWarGame.menuScreen);
        }
        for (int i = 1; i <= 255; i++){
            if (Gdx.input.isKeyJustPressed(i)) {
                if (nameString == null){
                    nameString = "";
                }
                else nameString += Input.Keys.toString(i);
                name = "Name : " + nameString;
                //System.out.println(test);
            }
        }
        // Вывод имени
        standartFont.draw(batch, name, Gdx.graphics.getWidth()/16, Gdx.graphics.getHeight() - 60);
    }

    @Override
    public void show() {
        help_name = "Input name";
    }

    @Override
    public void render(float delta) {
        Gdx.gl.glViewport(0, 0, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT | GL20.GL_DEPTH_BUFFER_BIT);
        batch.setProjectionMatrix(camera.combined);
        batch.begin();
        // Вывод подписи
        standartFont.draw(batch, help_name, Gdx.graphics.getWidth()/4, Gdx.graphics.getHeight() - 20);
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
