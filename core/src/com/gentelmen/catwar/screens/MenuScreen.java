package com.gentelmen.catwar.screens;

import com.badlogic.gdx.Application;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.ScreenAdapter;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.*;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.math.Vector3;
import com.gentelmen.catwar.CatWarGame;
import com.gentelmen.catwar.GameConfig;
import com.gentelmen.catwar.OnlineManager;

/**
 * Отображение главного меню игры
 */
public class MenuScreen extends ScreenAdapter {

    private CatWarGame game;
    private SpriteBatch batch;
    private OrthographicCamera camera;
    private BitmapFont standartFont;
    private CharSequence version;
    private CharSequence commit;
    private CharSequence session;
    // Текстуры
    private Texture backGroundTexture;
    private Texture logoTexture;
    private Texture startTexture;
    private Texture settingsTexture;
    private Texture aboutTexture;
    private Texture exitTexture;
    // Спрайты
    private Sprite logoSprite;
    private Sprite startSprite;
    private Sprite settingsSprite;
    private Sprite aboutSprite;
    private Sprite exitSprite;
    // Вектор для хранения координат щелчка мыши
    Vector3 temp = new Vector3();
    // Переменная для сдвига изображения по Y
    int srcy;

    public MenuScreen(CatWarGame game) {
        this.game = game;
        // Получение ширины и высоты окна
        float width = Gdx.graphics.getWidth();
        float height = Gdx.graphics.getHeight();
        // Инициализация и установка камеры
        camera = new OrthographicCamera(width, height);
        camera.setToOrtho(false);

        batch = new SpriteBatch();
        // Установка шрифта
        standartFont = new BitmapFont(Gdx.files.internal("fonts/chava.fnt"), false);
        standartFont.getData().setScale(1);
        // Получение версии приложения
        version = GameConfig.gameVersion;
        // Получение последнего коммита
        commit = GameConfig.gameGitInfo;
        // Получение текущей сессии
        session = OnlineManager.getSessionKey();
        // Инициализация текстур
        backGroundTexture = new Texture(Gdx.files.internal("images/background.png"));
        logoTexture = new Texture(Gdx.files.internal("images/logo.png"));
        startTexture = new Texture(Gdx.files.internal("images/start.png"));
        settingsTexture = new Texture(Gdx.files.internal("images/settings.png"));
        aboutTexture = new Texture(Gdx.files.internal("images/about.png"));
        exitTexture = new Texture(Gdx.files.internal("images/exit.png"));
        // Повторение текстуры фона 
        backGroundTexture.setWrap(Texture.TextureWrap.Repeat, Texture.TextureWrap.Repeat);
        // Инициализация спрайтов
        logoSprite = new Sprite(logoTexture);
        startSprite = new Sprite(startTexture);
        settingsSprite = new Sprite(settingsTexture);
        aboutSprite = new Sprite(aboutTexture);
        exitSprite = new Sprite(exitTexture);
        // Параметры логотипа
        logoSprite.setSize(logoSprite.getWidth() * (width / 6500f), logoSprite.getHeight() * (width / 6500f));

        if (Gdx.app.getType() == Application.ApplicationType.Desktop) {
            // Размеры кнопок (desktop)
            //startSprite.setSize(startSprite.getWidth() * (width / 2000f), startSprite.getHeight() * (width / 2000f));
            settingsSprite.setSize(settingsSprite.getWidth() * (width / 2000f), settingsSprite.getHeight() * (width / 2000f));
            aboutSprite.setSize(aboutSprite.getWidth() * (width / 2000f), aboutSprite.getHeight() * (width / 2000f));
            exitSprite.setSize(exitSprite.getWidth() * (width / 2000f), exitSprite.getHeight() * (width / 2000f));
            // Расположение кнопок (desktop)
            logoSprite.setPosition((width / 2f - logoSprite.getWidth() / 2f), width / 3f);
            //startSprite.setPosition((width / 2f - startSprite.getWidth() / 2f) , width / 4.1f);
            settingsSprite.setPosition((width / 2f - settingsSprite.getWidth() / 2f), width / 5.5f);
            aboutSprite.setPosition((width / 2f - aboutSprite.getWidth() / 2f), width / 8.5f);
            exitSprite.setPosition((width / 2f - exitSprite.getWidth() / 2f), width / 18.5f);
        } else {
            // Размеры кнопок (web)
            startSprite.setSize(startSprite.getWidth() * (width / 3000f) - 35f, startSprite.getHeight() * (width / 3000f));
            settingsSprite.setSize(settingsSprite.getWidth() * (width / 3000f) - 35f, settingsSprite.getHeight() * (width / 3000f));
            aboutSprite.setSize(aboutSprite.getWidth() * (width / 3000f) - 35f, aboutSprite.getHeight() * (width / 3000f));
            // Расположение кнопок (web)
            logoSprite.setPosition((width / 2f - logoSprite.getWidth() / 2f), width / 4f);
            startSprite.setPosition((width / 2f - startSprite.getWidth() / 2f), width / 6.8f);
            settingsSprite.setPosition((width / 2f - settingsSprite.getWidth() / 2f), width / 10f);
            aboutSprite.setPosition((width / 2f - aboutSprite.getWidth() / 2f), width / 18.5f);
        }
    }

    public void touch() {
        if (Gdx.input.justTouched()) {
            temp.set(Gdx.input.getX(), Gdx.input.getY(), 0);
            camera.unproject(temp);
            float touchX = temp.x;
            float touchY = temp.y;
            // Действие кнопки Start
            if ((touchX >= startSprite.getX()) && touchX <= (startSprite.getX() + startSprite.getWidth())
                    && (touchY >= startSprite.getY()) && touchY <= (startSprite.getY() + startSprite.getHeight())) {
                //game.setScreen(CatWarGame.gameScreen);
                Gdx.app.log("TEST", "START!!!");
                CatWarGame.gameScreen.soundManager.StopMenuMusics();
            }
            // Действие кнопки Settings
            if ((touchX >= settingsSprite.getX()) && touchX <= (settingsSprite.getX() + settingsSprite.getWidth())
                    && (touchY >= settingsSprite.getY()) && touchY <= (settingsSprite.getY() + settingsSprite.getHeight())) {
                game.setScreen(CatWarGame.settingsScreen);
            }
            // Действие кнопки About
            if ((touchX >= aboutSprite.getX()) && touchX <= (aboutSprite.getX() + aboutSprite.getWidth())
                    && (touchY >= aboutSprite.getY()) && touchY <= (aboutSprite.getY() + aboutSprite.getHeight())) {
                game.setScreen(CatWarGame.aboutScreen);
            }
            // Действие кнопки Exit
            if ((touchX >= exitSprite.getX()) && touchX <= (exitSprite.getX() + exitSprite.getWidth())
                    && (touchY >= exitSprite.getY()) && touchY <= (exitSprite.getY() + exitSprite.getHeight())) {
                Gdx.app.exit();
            }
        }
    }

    @Override
    public void show() {
        // Музыка в главном меню
        CatWarGame.gameScreen.soundManager.PlayMainMenu();
        // Получение текущей сессии
        session = OnlineManager.getSessionKey();
    }

    @Override
    public void render(float delta) {
        Gdx.gl.glViewport(0, 0, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT | GL20.GL_DEPTH_BUFFER_BIT);
        // Отрисовка всех элементов главного меню
        batch.begin();
        // Фон
        batch.draw(backGroundTexture, 0, 0, 0, srcy, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
        srcy += 2;
        // Логотип
        logoSprite.draw(batch);
        // Текст
        standartFont.draw(batch, version, Gdx.graphics.getWidth() - 50, 20, 0, 1, false);
        standartFont.draw(batch, commit, Gdx.graphics.getWidth() - 50, 40, 0, 1, false);
        if (OnlineManager.getOnlineStatus()) {
            standartFont.draw(batch, session, Gdx.graphics.getWidth() - 50, 60, 0, 1, false);
        }
        // Спрайты
        startSprite.draw(batch);
        settingsSprite.draw(batch);
        aboutSprite.draw(batch);
        if (Gdx.app.getType() == Application.ApplicationType.Desktop) {
            exitSprite.draw(batch);
        }
        // Ожидание клика по кнопке

        /*ShapeRenderer sr = new ShapeRenderer();
        sr.setColor(Color.RED);
        sr.setProjectionMatrix(camera.combined);
        sr.begin(ShapeRenderer.ShapeType.Filled);
        sr.rectLine(startSprite.getBoundingRectangle().getX(), startSprite.getBoundingRectangle().getY(), startSprite.getBoundingRectangle().getX() + startSprite.getBoundingRectangle().getWidth(), startSprite.getBoundingRectangle().getY() + startSprite.getBoundingRectangle().getHeight(), 1f);
        sr.end();*/

        touch();
        batch.end();
    }

    @Override
    public void resize(int width, int height) {
        // Рассчитываем коэффициент для масштабирование по вертикали
        float koefX = (float) width / 640;
        // Рассчитываем коэффициент для масштабирование по горизонтали
        float koefY = (float) height / 480;
        // Находим меньший из этих коэффициентов
        float mincoef = koefX > koefY ? koefY : koefX;
        // Отрисовываем окно в соответствии с изменениями размера окна
        batch.getProjectionMatrix().setToOrtho2D(0, 0, width / mincoef, height / mincoef);
        camera.setToOrtho(false, width / mincoef, height / mincoef);

        // Параметры логотипа
        logoSprite.setOriginCenter();
        logoSprite.setScale(0.8f);
        logoSprite.setPosition(width / mincoef / 2 - logoSprite.getWidth() / 2, height / mincoef / 2 - logoSprite.getHeight() / 2);


        //startSprite.setSize(startSprite.getWidth() * (width / 2000f), startSprite.getHeight() * (width / 2000f));
        startSprite.setOriginCenter();
        startSprite.setScale(1f);
        startSprite.setPosition(width / mincoef / 2 - startSprite.getWidth() / 2, height / mincoef / 2 - startSprite.getHeight());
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
        // НЕ НУЖЕН
    }
}
