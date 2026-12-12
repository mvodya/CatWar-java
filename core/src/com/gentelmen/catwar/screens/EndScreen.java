package com.gentelmen.catwar.screens;

import com.badlogic.gdx.*;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.math.Matrix4;
import com.gentelmen.catwar.CatWarGame;
import com.gentelmen.catwar.GameConfig;
import com.gentelmen.catwar.OnlineManager;

public class EndScreen extends ScreenAdapter implements InputProcessor{

    private CatWarGame game;
    private SpriteBatch batch;

    private Texture backTexture;
    private TextureRegion back;
    int rotation, maxSymbols, timer;

    Matrix4 normalProjection;

    BitmapFont standartFont, bigFont, smallFont;
    CharSequence name, hint, hint2, inf_score, inf_difficulty, inf_time, title, warning;
    String nameString;

    public EndScreen(final CatWarGame game){
        this.game = game;

        float width = Gdx.graphics.getWidth();
        float height= Gdx.graphics.getHeight();

        batch = new SpriteBatch();

        rotation = 0;
        maxSymbols = 20;
        timer = 0;

        //Шрифт надписи
        standartFont = new BitmapFont(Gdx.files.internal("fonts/chava.fnt"), false);
        bigFont = new BitmapFont(Gdx.files.internal("fonts/chava.fnt"), false);
        smallFont = new BitmapFont(Gdx.files.internal("fonts/chava.fnt"), false);
        standartFont.getData().setScale(1.5f);
        bigFont.getData().setScale(5);
        smallFont.getData().setScale(0.7f);

        backTexture = new Texture(Gdx.files.internal("images/background.png"));
        back = new TextureRegion(backTexture);

        // Матрица для выравнивания текста
        normalProjection = new Matrix4().setToOrtho2D(0, 0, width,  height);

        title = "G a m e  O v e r";
        hint = "Only English and numbers without spaces";
        name = "Input your name: ";
        nameString = "";
        inf_score = "Your score: ";
        inf_difficulty = "Difficulty: ";
        inf_time = "Time in the game: ";
        warning = "";
        hint2 = "Press enter to continue";
    }

    @Override
    public void show() {
        // Указываем обработчик ввода
        Gdx.input.setInputProcessor(this);
        CatWarGame.gameScreen.soundManager.sound_gameover.play(0.25f);
        int timegame = (int)CatWarGame.gameScreen.gameTime;
        bigFont.setColor(10 + CatWarGame.gameScreen.player.getScore()/10, CatWarGame.gameScreen.gameTime/1000, 0, 1);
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
        back.setRegion(0,0, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
    }

    @Override
    public void render(float delta) {
        rotation++;
        float width = Gdx.graphics.getWidth()/32, height = Gdx.graphics.getHeight()/2;
        normalProjection.setToOrtho2D(0, 0, Gdx.graphics.getWidth(),  Gdx.graphics.getHeight());
        batch.setProjectionMatrix(normalProjection);
        batch.begin();
        // Фон экрана
        batch.draw(back, 0, 0, Gdx.graphics.getWidth()/2, height, Gdx.graphics.getWidth(), Gdx.graphics.getHeight(), 2, 2, rotation /4 + delta);
        // Вывод текста
        bigFont.draw(batch, title, Gdx.graphics.getWidth()/2.1f, Gdx.graphics.getHeight() - 40, 100, 1, false);
        smallFont.draw(batch, hint, width, height, 250, 1, false);
        standartFont.draw(batch, name, width, height - 20);
        standartFont.draw(batch, inf_score, width, height - 50);
        standartFont.draw(batch, inf_difficulty, width, height - 80);
        standartFont.draw(batch, inf_time, width, height - 110);
        standartFont.draw(batch, hint2, Gdx.graphics.getWidth()/2.8f, Gdx.graphics.getHeight()/6);
        if (timer != 0){
            smallFont.draw(batch, warning, Gdx.graphics.getWidth()/3f, height);
            timer--;
        }
        else {
            warning = "";
            smallFont.draw(batch, warning, Gdx.graphics.getWidth()/3, height);
            timer = 0;
        }
        batch.end();
        if (rotation == 1440) rotation = 0;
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
            CatWarGame.gameScreen.soundManager.sound_gameover.stop();
            if (nameString.length() > 0) {
                // Записываем рекорд
                OnlineManager.registerRecord(nameString, CatWarGame.gameScreen.player.getScore(), CatWarGame.gameScreen.spawnCoordinator.megacatKillCount, CatWarGame.gameScreen.spawnCoordinator.trishipKillCount, (int)CatWarGame.gameScreen.gameTime, GameConfig.difficulty, CatWarGame.gameScreen.player.shotsCount);
            }
            game.setScreen(CatWarGame.menuScreen);
            return true;
        }

        if (keycode == Input.Keys.BACKSPACE && nameString.length() > 0){
            nameString = nameString.substring(0, nameString.length() - 1);
            name = "Input your name: " + nameString;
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
            if (nameString.length() < maxSymbols) {
                nameString += character;
                name = "Input your name: " + nameString;
                return true;
            }
            else{
                warning = "! Warning !  Exceeded the number of characters";
                timer = 80;
            }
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
    public boolean touchCancelled(int screenX, int screenY, int pointer, int button) {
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
    public boolean scrolled(float amountX, float amountY) {
        return false;
    }
}
