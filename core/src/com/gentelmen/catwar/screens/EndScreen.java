package com.gentelmen.catwar.screens;

import com.badlogic.gdx.*;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.math.Matrix4;
import com.gentelmen.catwar.CatWarGame;
import com.gentelmen.catwar.GameConfig;

public class EndScreen extends ScreenAdapter implements InputProcessor{

    private CatWarGame game;
    private SpriteBatch batch;

    private Texture backTexture;
    private TextureRegion back;
    int i = 0;

    Matrix4 normalProjection;

    BitmapFont standartFont, bigFont;
    CharSequence name, hint, inf_score, inf_difficulty, inf_time, title;
    String nameString;

    public EndScreen(final CatWarGame game){
        this.game = game;

        float width = Gdx.graphics.getWidth();
        float height= Gdx.graphics.getHeight();

        batch = new SpriteBatch();

        //Шрифт надписи
        standartFont = new BitmapFont(Gdx.files.internal("fonts/chava.fnt"), false);
        bigFont = new BitmapFont(Gdx.files.internal("fonts/chava.fnt"), false);
        standartFont.getData().setScale(1.5f);
        bigFont.getData().setScale(5);


        backTexture = new Texture(Gdx.files.internal("images/background.png"));
        back = new TextureRegion(backTexture);

        // Матрица для выравнивания текста
        normalProjection = new Matrix4().setToOrtho2D(0, 0, width,  height);

        title = "G a m e  O v e r";
        hint = "Input name";
        name = "Name : ";
        nameString = "";
        inf_score = "Your score: ";
        inf_difficulty = "Difficulty: ";
        inf_time = "Time in the game: ";
    }

    @Override
    public void show() {
        // Указываем обработчик ввода
        Gdx.input.setInputProcessor(this);
        CatWarGame.gameScreen.soundManager.sound_gameover.play(0.25f);
    }

    @Override
    public void render(float delta) {
        i++;
        int timegame = (int)CatWarGame.gameScreen.gameTime;
        // Если раскомментировать то фон не будет расплываться
//        Gdx.gl.glViewport(0, 0, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
//        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT | GL20.GL_DEPTH_BUFFER_BIT);
        normalProjection.setToOrtho2D(0, 0, Gdx.graphics.getWidth(),  Gdx.graphics.getHeight());
        batch.setProjectionMatrix(normalProjection);
        bigFont.setColor(10 + CatWarGame.gameScreen.player.getScore()/10, CatWarGame.gameScreen.gameTime/100, 0, 1);
        inf_score = "Your score: " + CatWarGame.gameScreen.player.getScore();
        switch (GameConfig.difficulty){
            case 0:
                inf_difficulty = "Difficulty: easy";
                break;
            case 1:
                inf_difficulty = "Difficulty: normal";
                break;
            case 2:
                inf_difficulty = "Difficulty: hard";
                break;
        }
        if (timegame < 60) {
            // Вывод только секунд
            inf_time = "Game time: " + timegame + "s";
        } else {
            // Вывод и секунд, и минут, при их наличии
            inf_time = "Game time: " + timegame/60 + "m " + timegame%60 + "s";
        }
        batch.begin();
        // Фон экрана
        // Делает текстуру темнее(прозрачнее). Из-за setColor фон начинает расплываться
        batch.setColor(255, 255, 255, 0.3f);
        back.setRegion(0,0, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
        // Отрисовывает фон
        batch.draw(back, 0, 0, Gdx.graphics.getWidth()/2, Gdx.graphics.getHeight()/2, Gdx.graphics.getWidth(), Gdx.graphics.getHeight(), 2, 2, i/4 + delta);
        // Вывод текста
        bigFont.draw(batch, title, Gdx.graphics.getWidth()/2.1f, Gdx.graphics.getHeight() - 40, 100, 1, false);
        standartFont.draw(batch, hint, Gdx.graphics.getWidth()/2, Gdx.graphics.getHeight()/2 + 40, 1, 1, false);
        standartFont.draw(batch, name, Gdx.graphics.getWidth()/32, Gdx.graphics.getHeight()/2 - 20);
        standartFont.draw(batch, inf_score, Gdx.graphics.getWidth()/32, Gdx.graphics.getHeight()/2 - 50);
        standartFont.draw(batch, inf_difficulty, Gdx.graphics.getWidth()/32, Gdx.graphics.getHeight()/2 - 80);
        standartFont.draw(batch, inf_time, Gdx.graphics.getWidth()/32, Gdx.graphics.getHeight()/2 - 110);
        batch.end();
        if (i == 1440) i = 0;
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
            CatWarGame.gameScreen.soundManager.sound_gameover.stop();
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
        return  (c >= 'a' && c <= 'z') ||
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
