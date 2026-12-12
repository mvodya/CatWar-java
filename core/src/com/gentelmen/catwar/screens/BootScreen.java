package com.gentelmen.catwar.screens;

import com.badlogic.gdx.Application;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.ScreenAdapter;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.PerspectiveCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Vector3;
import com.gentelmen.catwar.CatWarGame;
import com.gentelmen.catwar.ui.HatRenderer;

/**
 * Отображение <s>прикольного</s> логотипа при старте программы
 */
public class BootScreen extends ScreenAdapter {
    // Экземпляр приложения
    private CatWarGame game;

    // Камера
    public PerspectiveCamera camera;
    private Vector3 startCameraPosition = new Vector3(0f, 3f, 0f);

    // Отрисовка 2D для логотипа
    private SpriteBatch batch;

    // Джентельменская шляпа
    private final HatRenderer hatRenderer;

    // Время для анимаций
    private float timer = 0f;

    private Texture digTexture;
    private Texture startTexture;

    private Sprite digSprite;
    private Sprite startSprite;

    private boolean exitBoot = false;
    private float exitTime;

    float metawait = 0f;

    public BootScreen(CatWarGame game, HatRenderer hatRenderer) {
        this.game = game;

        // Инициализация джентельменской шляпы
        this.hatRenderer = hatRenderer;

        // Отрисовка 2D для логотипа
        batch = new SpriteBatch();

        // Подгурзка логотипа
        digTexture = new Texture(Gdx.files.internal("images/gentlememens_dig.png"));
        digSprite = new Sprite(digTexture);
        digSprite.setAlpha(0f);

        // Подгрузка еще чего-то
        startTexture = new Texture(Gdx.files.internal("images/any_key_start.png"));
        startSprite = new Sprite(startTexture);
        startSprite.setAlpha(0f);

        // Создаем камеру
        camera = new PerspectiveCamera(67, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
        // Указываем позицию камеры
        camera.position.set(new Vector3(3f, 3f, 3f));
        camera.lookAt(0f, 0f, 0f);
        camera.near = 1f;
        camera.far = 300f;
        camera.update();

        // Задержка для веба
        if (Gdx.app.getType() == Application.ApplicationType.WebGL) metawait = 3f;
    }

    @Override
    public void show() {
        CatWarGame.gameScreen.soundManager.sound_boot.play(0.1f, 1,1);
    }

    float angle = 0f;

    @Override
    public void render(float delta) {
        if (metawait > 0f) {
            metawait -= delta;
            return;
        }
        timer += delta;

        if (timer < 1.5f) camera.position.set(timer*3, 3f, timer*3);
        camera.lookAt(0f, -1f, 0f);
        camera.update();

        if (timer > 1.7f && timer < 3f) digSprite.setAlpha(MathUtils.clamp(timer - 1.7f, 0f, 1f));
        if (timer > 6f && timer < 8f) {
            digSprite.setAlpha(MathUtils.clamp(1f - (timer - 6.0f), 0f, 1f));
        }

        if (timer > 8f && !exitBoot) {
            startSprite.setAlpha((MathUtils.sin(timer * 2 - 10.85f) + 1f) / 2f);
            if (Gdx.input.isKeyPressed(Input.Keys.ANY_KEY)) {
                exitBoot = true;
                exitTime = timer;
                startSprite.setAlpha(0f);

            }
        }

        if (exitBoot) {
            if (camera.position.dst(startCameraPosition) > 0.1f) {
                Vector3 deltaPos = camera.position.cpy().sub(startCameraPosition).nor().scl(delta * 8f);
                camera.position.sub(deltaPos);
            } else {
                CatWarGame.gameScreen.soundManager.sound_boot.dispose();
                game.setScreen(CatWarGame.menuScreen);
            }
        }

        angle += delta * 15f;

        // Быстрый пропуск
        if (Gdx.input.isKeyPressed(Input.Keys.ESCAPE)) {
            CatWarGame.gameScreen.soundManager.sound_boot.dispose();
            game.setScreen(CatWarGame.menuScreen);
        }

        // Чистим кадр
        Gdx.gl.glViewport(0, 0, Gdx.graphics.getBackBufferWidth(), Gdx.graphics.getBackBufferHeight());
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT | GL20.GL_DEPTH_BUFFER_BIT);

        // Начало отрисовки c шейдером
        hatRenderer.draw(camera, angle, 0f);
        // Конец отрисовки

        // Начало отрисовки логотипа
        batch.begin();
        digSprite.draw(batch);
        startSprite.draw(batch);
        batch.end();
        // Конец отрисовки
    }

    @Override
    public void resize(int width, int height) {
        // Меняем разрешение для камеры
        camera.viewportWidth = width;
        camera.viewportHeight = height;

        float scale = (float) width/1880;

        digSprite.setScale(scale);
        digSprite.setPosition((width / 2f) - (digSprite.getWidth() / 2),  (height / 2f) - (digSprite.getHeight() / 2) - (height / 3f));

        startSprite.setScale(scale);
        startSprite.setPosition((width / 2f) - (startSprite.getWidth() / 2),  (height / 2f) - (startSprite.getHeight() / 2) - (height / 3f));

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
        digTexture.dispose();
        startTexture.dispose();
        batch.dispose();
    }


}
