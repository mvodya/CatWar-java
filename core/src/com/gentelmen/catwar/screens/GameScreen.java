package com.gentelmen.catwar.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.ScreenAdapter;
import com.badlogic.gdx.assets.AssetManager;
import com.badlogic.gdx.audio.Sound;
import com.badlogic.gdx.controllers.Controllers;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.PerspectiveCamera;
import com.badlogic.gdx.graphics.g3d.Environment;
import com.badlogic.gdx.graphics.g3d.Model;
import com.badlogic.gdx.graphics.g3d.ModelBatch;
import com.badlogic.gdx.graphics.g3d.ModelCache;
import com.badlogic.gdx.graphics.g3d.attributes.ColorAttribute;
import com.badlogic.gdx.graphics.g3d.environment.DirectionalLight;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.utils.Array;
import com.gentelmen.catwar.CatWarGame;
import com.gentelmen.catwar.GameConfig;
import com.gentelmen.catwar.SoundManager;
import com.gentelmen.catwar.map.GameMap;
import com.gentelmen.catwar.map.SpawnCoordinator;
import com.gentelmen.catwar.objects.GameObject;
import com.gentelmen.catwar.objects.entity.Megacat;
import com.gentelmen.catwar.objects.entity.Player;
import com.gentelmen.catwar.objects.fx.FX;
import com.gentelmen.catwar.ui.DebugUI;
import com.gentelmen.catwar.ui.GameUI;

import java.util.Iterator;

/**
 * Отображение, рендер и управление игровым процессом.
 * Тут хранятся все важные запчасти игрового процесса, такие как композитор карты, массив игровых объектов,
 * координатор спавна, экземпляр игрока. Реализация камеры закопана где-то тут.
 */
public class GameScreen extends ScreenAdapter {
    // Экземпляр приложения
    public CatWarGame game;

    // Игровая камера, следящая за игроком
    public PerspectiveCamera camera;
    // Точка, за которой будет следить камера
    public Vector3 cameraPivot;

    // Освещение / окружение
    public Environment environment;
    // Главный отрисовщик 3D моделей
    public ModelBatch modelBatch;

    // Игровая карта
    public GameMap gameMap;
    // Время c момента старта игры
    public float gameTime = 0f;
    // Игровая пауза
    public boolean gamePause = false;

    // Игровой интерфейс
    public GameUI gameUI;
    // Интерфейс отладчика
    public DebugUI debugUI;
    // Включен ли отладчик? (разумеется, по умолчанию нет)
    public boolean debugMode = false;
    // Отладчик включается и выключается на клавишу F12 или апостров ' (расположен около enter)

    // Массив игровых объектов
    public Array<GameObject> gameObjects = new Array<GameObject>();
    // Массив эффектов
    public Array<FX> gameFXs = new Array<FX>();
    // Экземпляр игрока
    public Player player;

    // Координатор спавна врагов
    public SpawnCoordinator spawnCoordinator;
    // Таймер вызова координатора спавна врагов
    private float spawnCoordinatorTimer = 3f;

    // Менеджер 3D ассетов
    public AssetManager assetManager = new AssetManager();

    public SoundManager soundManager = new SoundManager();

    // Конструктор игрового окна
    public GameScreen(CatWarGame game) {
        this.game = game;

        // Создаем отрисовщик 3D моделей
        modelBatch = new ModelBatch();

        // Загрузка ассетов
        assetManager.load("models/gentlemen-hat.g3dj", Model.class);
        assetManager.load("models/triship.g3dj", Model.class);
        assetManager.load("models/megacat.g3dj", Model.class);
        assetManager.load("models/megacat_head.g3dj", Model.class);
        assetManager.load("models/roads.g3dj", Model.class);
        assetManager.load("models/buildings.g3dj", Model.class);
        assetManager.load("models/bridge.g3dj", Model.class);
        assetManager.load("models/bomb.g3dj", Model.class);
        assetManager.load("models/heal.g3dj", Model.class);
        // Блокировка и ожидания полной загрузки ассетов, указанных выше
        assetManager.finishLoading();

        // Создаем окружение (свет)
        environment = new Environment();
        // Общий свет
        environment.set(new ColorAttribute(ColorAttribute.AmbientLight, 0.4f, 0.4f, 0.4f, 1f));
        environment.add(new DirectionalLight().set(0.8f, 0.8f, 0.8f, -1f, -0.8f, -0.2f));

        // Создаем карту
        gameMap = new GameMap(assetManager);
        // Генерируем (т.е. загружаем) карту
        gameMap.generate();
        // Создаем кеш карты
        gameMap.caching();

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
        // Выгрузка всех объектов
        GameObject object;
        Iterator<GameObject> objectIterator = gameObjects.iterator();
        while (objectIterator.hasNext()) {
            object = objectIterator.next();
            // Выгружаем объект
            object.dispose();
            // Удаляем итератор
            objectIterator.remove();
        }

        // Создаем игрока
        player = new Player(this, new Vector3(10, GameConfig.gameHeight, 10));
        gameObjects.add(player);

        // При старте камера следит за игроком
        cameraPivot = player.getPosition();

        // Создаем камеру
        camera = new PerspectiveCamera(67, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
        // Указываем позицию камеры
        camera.position.set(cameraPivot.x + 8f, cameraPivot.y + 10f, cameraPivot.z + 8f);
        camera.lookAt(cameraPivot);
        camera.near = 1f;
        camera.far = 300f;
        camera.update();

        // Указываем обработчик ввода (это будет игрок)
        Gdx.input.setInputProcessor(player);
        // Указываем обработчик воода геймпадов
        Controllers.addListener(player);

        // Обнуляем игровое время
        gameTime = 0f;
        // Сбрасываем систему спавна
        spawnCoordinator.restart();
    }

    // Вызывается при отрисовке кадра
    @Override
    public void render(float delta) {
        // Обновляем игровую логику
        if (!gamePause) tick(delta);

        // Чистим кадр
        Gdx.gl.glViewport(0, 0, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT | GL20.GL_DEPTH_BUFFER_BIT);

        // Обновление позиции камеры
        cameraUpdate(delta);

        // Начало 3D отрисовки
        modelBatch.begin(camera);
        // Отрисовка карты
        if (GameConfig.showCityMap) modelBatch.render(gameMap.getCache(), environment);
        // Отрисовка игровых объектов
        for(GameObject object : gameObjects) {
            modelBatch.render(object.getInstance(), environment);
        }
        // Отрисовка эффектов
        for (FX fx : gameFXs) {
            modelBatch.render(fx.getInstance(), environment);
        }
        modelBatch.end();
        // Конец 3D отрисовки

        // Отрисовка игрового интерфейса
        gameUI.render(delta);
        // Отрисовка отладчика (если включен)
        if(debugMode) debugUI.render(delta);
    }

    // Обновление позиции камеры
    void cameraUpdate(float delta) {
        // Перерасчет точки, за которой движется камера
        // Плавное изменение координат за позицией игрока
        cameraPivot = cameraPivot.lerp(player.getPosition(), MathUtils.clamp(cameraPivot.dst(player.getPosition()) * delta * 2f, 0f, 1f));
        Vector3 deltaPlayerPos = cameraPivot.cpy().sub(camera.position);
        deltaPlayerPos.y = 0;
        deltaPlayerPos.nor();
        deltaPlayerPos.scl(MathUtils.clamp((camera.position.dst(cameraPivot))-15f, -0.5f, 1f));
        camera.position.add(deltaPlayerPos);
        // Указываем поворот камеры
        camera.lookAt(player.getPosition());
        // Указываем верх камеры, для избежания "тупых" поворотов
        camera.up.set(0, 1, 0);
        camera.update();
    }

    // Временные вектора для расчета коллизий
    private Vector3 objectPos = new Vector3();
    private Vector3 objectOtherPos = new Vector3();

    // Игровая логика
    void tick(float delta) {
        // Подсчет игрового времени
        gameTime += delta;
        // Переьор всех игровых объектов и вызов обновления для каждого
        GameObject object;
        Iterator<GameObject> objectIterator = gameObjects.iterator();
        while (objectIterator.hasNext()) {
            object = objectIterator.next();
            if (!object.tick(delta)) { // Если после обновления объект вернет false, значит его надо выгрузить
                // Подсчет существ для координатора спавна
                spawnCoordinator.killCounter(object);
                // Выгружаем объект
                object.dispose();
                // Удаляем итератор
                objectIterator.remove();
                continue;
            }
            // Проверка коллизии
            object.getInstance().transform.getTranslation(objectPos);
            float objectRadius = object.getColliderRadius();
            for (int i = 0; i < gameObjects.size; i++) {
                GameObject other = gameObjects.get(i);
                // Не проверяем коллизию для самого себя
                if (other == object) continue;
                other.getInstance().transform.getTranslation(objectOtherPos);
                float checker = objectPos.dst(objectOtherPos) - objectRadius - other.getColliderRadius();
                // Сообщаем, если происходит пересечение радиусов
                if (checker < 0) object.collision(other);
            }
        }

        // Таймер координатора спавна
        spawnCoordinatorTimer -= delta;
        if (spawnCoordinatorTimer < 0) {
            spawnCoordinatorTimer = 1f;
            // Вызов обновления координатора спавна
            spawnCoordinator.update();
        }

        // Обновление эффектов
        FX fx;
        Iterator<FX> fxIterator = gameFXs.iterator();
        // Перебор всех FX объектов
        while (fxIterator.hasNext()) {
            fx = fxIterator.next();
            if (!fx.tick(delta)) {
                // Выгружаем объект
                fx.dispose();
                // Удаляем итератор
                fxIterator.remove();
            }
        }
    }

    // При изменении разрешения окна (работает на ПК)
    @Override
    public void resize(int width, int height) {
        // Меняем разрешение для камеры
        camera.viewportWidth = width;
        camera.viewportHeight = height;

        // Сообщаем об изменениях интерфейсу
        gameUI.resize(width, height);
        debugUI.resize(width, height);
    }

    @Override
    public void pause() {
        gamePause = true;
    }

    @Override
    public void resume() {
        gamePause = false;
    }

    @Override
    public void hide() {

    }

    @Override
    public void dispose() {
        // Выгрузка ресурсов
        modelBatch.dispose();
        assetManager.dispose();
        player.dispose();

        // Выгрузка всех объектов
        GameObject object;
        Iterator<GameObject> objectIterator = gameObjects.iterator();
        while (objectIterator.hasNext()) {
            object = objectIterator.next();
            // Выгружаем объект
            object.dispose();
            // Удаляем итератор
            objectIterator.remove();
        }
    }
}
