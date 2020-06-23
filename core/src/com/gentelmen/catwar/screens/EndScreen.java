package com.gentelmen.catwar.screens;

import com.badlogic.gdx.*;
import com.badlogic.gdx.controllers.Controllers;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Vector3;
import com.gentelmen.catwar.CatWarGame;

public class EndScreen extends ScreenAdapter implements InputProcessor{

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

        help_name = "Input name";
        name = "Name : ";
        nameString = "";
    }

    @Override
    public void show() {
        // Указываем обработчик ввода
        Gdx.input.setInputProcessor(this);
    }

    @Override
    public void render(float delta) {
        Gdx.gl.glViewport(0, 0, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT | GL20.GL_DEPTH_BUFFER_BIT);
        batch.setProjectionMatrix(camera.combined);
        batch.begin();
        // Вывод подписи
        standartFont.draw(batch, help_name, Gdx.graphics.getWidth()/4, Gdx.graphics.getHeight() - 20);
        standartFont.draw(batch, name, Gdx.graphics.getWidth()/16, Gdx.graphics.getHeight() - 60);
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

    @Override
    public boolean keyDown(int keycode) {
        if (keycode == Input.Keys.ENTER){
            Gdx.app.log("ONLINE", "Inputted name: [" + nameString + "]");
            game.setScreen(CatWarGame.menuScreen);
            return true;
        }

        if (keycode == Input.Keys.BACKSPACE && nameString.length() > 0){
            nameString = nameString.substring(0, nameString.length() - 1);
            name = "Name : " + nameString;
            return true;
        }
        return false;
    }

    @Override
    public boolean keyUp(int keycode) {
        return false;
    }

    @Override
    public boolean keyTyped(char character) {
        if (isAllowChar(character)) {
            nameString += character;
            name = "Name : " + nameString;
            return true;
        }
        return false;
    }

    private static boolean isAllowChar(char c) {
        return (c >= 'a' && c <= 'z') ||
                (c >= 'A' && c <= 'Z') ||
                (c >= '0' && c <= '9') ||
                (c == '_' || c == '-');
    }

    @Override
    public boolean touchDown(int screenX, int screenY, int pointer, int button) {
        return false;
    }

    @Override
    public boolean touchUp(int screenX, int screenY, int pointer, int button) {
        return false;
    }

    @Override
    public boolean touchDragged(int screenX, int screenY, int pointer) {
        return false;
    }

    @Override
    public boolean mouseMoved(int screenX, int screenY) {
        return false;
    }

    @Override
    public boolean scrolled(int amount) {
        return false;
    }
}
