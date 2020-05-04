package com.gentelmen.catwar.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.ScreenAdapter;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.PerspectiveCamera;
import com.badlogic.gdx.graphics.g3d.Environment;
import com.badlogic.gdx.graphics.g3d.ModelBatch;
import com.badlogic.gdx.graphics.g3d.attributes.ColorAttribute;
import com.badlogic.gdx.graphics.g3d.environment.DirectionalLight;
import com.badlogic.gdx.graphics.g3d.utils.CameraInputController;
import com.gentelmen.catwar.CatWarGame;
import com.gentelmen.catwar.map.GameMap;
import com.gentelmen.catwar.ui.DebugUI;
import com.gentelmen.catwar.ui.GameUI;

/**
 * Отображение и управление игровым процессом на игровой карте
 */
public class GameScreen extends ScreenAdapter {
    CatWarGame game;

    // Игровая камера, следящая за игроком
    public PerspectiveCamera camera;
    public CameraInputController camController;
    // Освещение / окружение
    public Environment environment;
    // Группа 3D моделей (для отрисоки)
    public ModelBatch modelBatch;

    // Игровая карта
    GameMap gameMap;

    // Интерфейс
    GameUI gameUI;
    DebugUI debugUI;

    public GameScreen(CatWarGame game) {
        this.game = game;

        modelBatch = new ModelBatch();

        // Создаем камеру
        // TODO: Вытащить в отдельный класс
        camera = new PerspectiveCamera(67, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
        camera.position.set(10f, 10f, 10f);
        camera.lookAt(0,0,0);
        camera.near = 1f;
        camera.far = 300f;
        camera.update();
        camController = new CameraInputController(camera);
        Gdx.input.setInputProcessor(camController);

        environment = new Environment();
        environment.set(new ColorAttribute(ColorAttribute.AmbientLight, 0.4f, 0.4f, 0.4f, 1f));
        environment.add(new DirectionalLight().set(0.8f, 0.8f, 0.8f, -1f, -0.8f, -0.2f));

        // Создаем карту
        gameMap = new GameMap();
        gameMap.Generate();
        gameMap.Caching();

        // Инициализируем интерфейс
        gameUI = new GameUI();
        gameUI.setup(this, gameMap);
        debugUI = new DebugUI();
        debugUI.setup(this, gameMap);
    }

    @Override
    public void show() {

    }

    @Override
    public void render(float delta) {
        Gdx.gl.glViewport(0, 0, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT | GL20.GL_DEPTH_BUFFER_BIT);

        camera.update();

        modelBatch.begin(camera);
        modelBatch.render(gameMap.getCache(), environment);
        //modelBatch.render(...);
        modelBatch.end();

        gameUI.render(delta);
        debugUI.render(delta);
    }

    @Override
    public void resize(int width, int height) {
        camera.viewportWidth = width;
        camera.viewportHeight = height;

        gameUI.resize(width, height);
        debugUI.resize(width, height);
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
        modelBatch.dispose();
    }
}
