package com.gentelmen.catwar.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.ScreenAdapter;
import com.badlogic.gdx.assets.AssetManager;
import com.badlogic.gdx.controllers.Controllers;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.PerspectiveCamera;
import com.badlogic.gdx.graphics.g3d.Environment;
import com.badlogic.gdx.graphics.g3d.Model;
import com.badlogic.gdx.graphics.g3d.ModelBatch;
import com.badlogic.gdx.graphics.g3d.ModelInstance;
import com.badlogic.gdx.graphics.g3d.attributes.ColorAttribute;
import com.badlogic.gdx.graphics.g3d.environment.DirectionalLight;
import com.badlogic.gdx.graphics.g3d.utils.CameraInputController;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.utils.Array;
import com.gentelmen.catwar.CatWarGame;
import com.gentelmen.catwar.GameConfig;
import com.gentelmen.catwar.map.GameMap;
import com.gentelmen.catwar.map.SpawnCoordinator;
import com.gentelmen.catwar.objects.GameObject;
import com.gentelmen.catwar.objects.entity.Player;
import com.gentelmen.catwar.objects.fx.FX;
import com.gentelmen.catwar.ui.DebugUI;
import com.gentelmen.catwar.ui.GameUI;

import java.util.Iterator;

/**
 * Отображение и управление игровым процессом на игровой карте
 */
public class GameScreen extends ScreenAdapter {
    CatWarGame game;

    // Игровая камера, следящая за игроком
    public PerspectiveCamera camera;
    public Vector3 cameraPivot;
    // Освещение / окружение
    public Environment environment;
    // Группа 3D моделей (для отрисоки)
    public ModelBatch modelBatch;

    // Игровая карта
    GameMap gameMap;
    // Время игры
    public float gameTime = 0f;

    // Интерфейс
    public GameUI gameUI;
    public DebugUI debugUI;
    // Включен ли режим debug?
    public boolean debugMode = false;

    // Массив игровых объектов
    public Array<GameObject> gameObjects = new Array<GameObject>();
    public Player player;

    // Координатор спавна врагов
    private float spawnCoordinatorTimer = 3f;
    public SpawnCoordinator spawnCoordinator;

    // 3D Ассеты
    public AssetManager assetManager = new AssetManager();

    public GameScreen(CatWarGame game) {
        this.game = game;

        modelBatch = new ModelBatch();

        // Загрузка ассетов
        assetManager.load("models/triship.g3dj", Model.class);
        assetManager.load("models/roads.g3dj", Model.class);
        assetManager.load("models/buildings.g3dj", Model.class);
        assetManager.finishLoading();

        // Создаем игрока
        player = new Player(this, new Vector3(10, GameConfig.gameHeight, 10));
        gameObjects.add(player);

        // Создаем камеру
        // TODO: Вытащить в отдельный класс
        camera = new PerspectiveCamera(67, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
        camera.position.set(player.getPosition().x + 8f, player.getPosition().y + 10f, player.getPosition().z + 8f);
        camera.lookAt(player.getPosition());
        camera.near = 1f;
        camera.far = 300f;
        camera.update();
        cameraPivot = player.getPosition();

        Gdx.input.setInputProcessor(player);
        Controllers.addListener(player);

        environment = new Environment();
        environment.set(new ColorAttribute(ColorAttribute.AmbientLight, 0.4f, 0.4f, 0.4f, 1f));
        environment.add(new DirectionalLight().set(0.8f, 0.8f, 0.8f, -1f, -0.8f, -0.2f));

        // Создаем карту
        gameMap = new GameMap(assetManager);
        gameMap.Generate();
        gameMap.Caching();

        // Координатор спавна врагов
        spawnCoordinator = new SpawnCoordinator(this);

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
        tick(delta);

        Gdx.gl.glViewport(0, 0, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT | GL20.GL_DEPTH_BUFFER_BIT);

        cameraUpdate(delta);

        modelBatch.begin(camera);
        modelBatch.render(gameMap.getCache(), environment);
        for(GameObject object : gameObjects) {
            modelBatch.render(object.getInstance(), environment);
        }
        modelBatch.end();

        gameUI.render(delta);
        if(debugMode) debugUI.render(delta);
    }

    void cameraUpdate(float delta) {
        cameraPivot = cameraPivot.lerp(player.getPosition(), MathUtils.clamp(cameraPivot.dst(player.getPosition()) * delta * 2f, 0f, 1f));
        Vector3 deltaPlayerPos = cameraPivot.cpy().sub(camera.position);
        deltaPlayerPos.y = 0;
        deltaPlayerPos.nor();
        deltaPlayerPos.scl(MathUtils.clamp((camera.position.dst(cameraPivot))-15f, -0.5f, 1f));
        camera.position.add(deltaPlayerPos);
        camera.lookAt(player.getPosition());
        camera.up.set(0, 1, 0);
        camera.update();
    }

    void tick(float delta) {
        gameTime += delta;
        GameObject object;
        Iterator<GameObject> objectIterator = gameObjects.iterator();
        while (objectIterator.hasNext()) {
            object = objectIterator.next();
            if (!object.tick(delta)) {
                spawnCoordinator.killCounter(object);
                object.dispose();
                objectIterator.remove();
                continue;
            }
            if (object instanceof FX) continue;
            // Collision check
            Vector3 objectPos = object.getPosition();
            float objectRadius = object.getColliderRadius();
            for (int i = 0; i < gameObjects.size; i++) {
                GameObject other = gameObjects.get(i);
                if (other == object || other instanceof FX) continue;
                float checker = objectPos.dst(other.getPosition()) - objectRadius - other.getColliderRadius();
                if (checker < 0) object.collision(other);
            }
        }

        spawnCoordinatorTimer -= delta;
        if (spawnCoordinatorTimer < 0) {
            spawnCoordinatorTimer = 1f;
            spawnCoordinator.update();
        }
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
