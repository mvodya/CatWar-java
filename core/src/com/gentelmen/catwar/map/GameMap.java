package com.gentelmen.catwar.map;

import com.badlogic.gdx.assets.AssetManager;
import com.badlogic.gdx.graphics.g3d.ModelCache;
import com.badlogic.gdx.graphics.g3d.ModelInstance;
import com.badlogic.gdx.utils.Array;
import com.gentelmen.catwar.GameConfig;
import com.gentelmen.catwar.screens.GameScreen;

/**
 * Занимается запуском композиторов (генерации и загрузки) и хранением кеша карты.
 */
public class GameMap {
    // Массив всех объектов карты (дя отрисовки не используется)
    private Array<ModelInstance> instances = new Array<ModelInstance>();
    // Кеш всех объектов карты, получается из массива выше и используется для отрисовки
    private ModelCache cache;

    // Композитор ландшафта
    private LandscapeComposer landscape;
    // Композитор строений (записанных в общей с ландшафтом карте)
    private BuildingsComposer buildings;
    // Композитор специальных строений (мостов, уникальных зданий)
    private SpecialBuildingsComposer specialBuildings;

    public GameMap(AssetManager assetManager) {
        // Подготовка композиторов
        landscape = new LandscapeComposer(assetManager);
        buildings = new BuildingsComposer(assetManager);
        specialBuildings = new SpecialBuildingsComposer(assetManager);
    }

    public void generate() {
        // Генерация карты
        // По сути карта состоит и чанков
        for(int z = 0; z < 50; z++) {
            for (int x = 0; x < 50; x++) {
                // Генерация вызывается для каждого чанка в отдельности
                instances.addAll(landscape.generate(x, z));
                instances.addAll(buildings.generate(x, z));
                instances.addAll(specialBuildings.generate(x, z));
            }
        }
    }

    // Кеширование всех объектов
    public void caching() {
        cache = new ModelCache();
        cache.begin();
        cache.add(instances);
        cache.end();
    }

    // Генерация и установка коллизии
    public void generateCollision(GameScreen gameScreen) {
        // Перебор чанков
        for(int z = 0; z < 50; z++) {
            for (int x = 0; x < 50; x++) {
                // Генерация коллизии для специальных объектов (например мостов)
                gameScreen.gameObjects.addAll(specialBuildings.generateCollision(gameScreen, x, z));
            }
        }
    }

    public ModelCache getCache() {
        return cache;
    }

    public int getSizeInstances() {
        return instances.size;
    }

    // Предоставляет информацию о наличии дороги по указаным координатам
    public boolean checkRoad(int x, int z) {
        // В случае, если координаты вылезают за границы карты
        if (x > GameConfig.mapSize || z > GameConfig.mapSize || x < 0 || z < 0) return false;
        // Проверяем наличие дороги
        return landscape.map[x][z] == 5;
    }
}
