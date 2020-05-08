package com.gentelmen.catwar.map;

import com.badlogic.gdx.assets.AssetManager;
import com.badlogic.gdx.graphics.g3d.ModelCache;
import com.badlogic.gdx.graphics.g3d.ModelInstance;
import com.badlogic.gdx.utils.Array;

public class GameMap {
    private Array<ModelInstance> instances = new Array<ModelInstance>();
    private ModelCache cache;

    private LandscapeComposer landscape;
    private BuildingsComposer buildings;

    public GameMap(AssetManager assetManager) {
        // TODO: Подготовка массивов карт
        landscape = new LandscapeComposer(assetManager);
        buildings = new BuildingsComposer(assetManager);
    }

    public void Generate() {
        // TODO: Генерация карты
        for(int z = 0; z < 50; z++) {
            for (int x = 0; x < 50; x++) {
                instances.addAll(landscape.generate(x, z));
                instances.addAll(buildings.generate(x, z));
            }
        }
    }

    // Кеширование моделей на карте
    public void Caching() {
        cache = new ModelCache();
        cache.begin();
        cache.add(instances);
        cache.end();
    }

    private void GenerateSpecialBuildings(int x, int z) {
        // TODO: Генерация специальных объектов (мостов, прикольных штук и т.п.)
    }

    private void SetupCollision() {
        // TODO: Генерация и установка коллизии
        // может эта стадия не понадобится, пока хз
    }

    public ModelCache getCache() {
        return cache;
    }

    public int getSizeInstances() {
        return instances.size;
    }
}
