package com.gentelmen.catwar.map;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Mesh;
import com.badlogic.gdx.graphics.VertexAttribute;
import com.badlogic.gdx.graphics.VertexAttributes;
import com.badlogic.gdx.graphics.g3d.Material;
import com.badlogic.gdx.graphics.g3d.Model;
import com.badlogic.gdx.graphics.g3d.ModelCache;
import com.badlogic.gdx.graphics.g3d.ModelInstance;
import com.badlogic.gdx.graphics.g3d.attributes.ColorAttribute;
import com.badlogic.gdx.graphics.g3d.utils.MeshBuilder;
import com.badlogic.gdx.graphics.g3d.utils.MeshPartBuilder;
import com.badlogic.gdx.graphics.g3d.utils.ModelBuilder;
import com.badlogic.gdx.utils.Array;

public class GameMap {
    private ModelBuilder modelBuilder;
    private Array<ModelInstance> instances = new Array<ModelInstance>();
    private ModelCache cache;

    public GameMap() {
        // TODO: Подготовка массивов карт
        modelBuilder = new ModelBuilder();
    }

    public void Generate() {
        // TODO: Генерация карты
        for(int z = 0; z < 100; z++) {
            for (int x = 0; x < 100; x++) {
                GenerateLandscape(x, z);
                GenerateBuildingsAndRoads(x, z);
                GenerateSpecialBuildings(x, z);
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

    private void GenerateLandscape(int x, int z) {
        // TODO: Генерация ландшафта
        ModelBuilder modelBuilder = new ModelBuilder();
        Model model = modelBuilder.createBox(0.5f, 0.5f, 0.5f,
                new Material(ColorAttribute.createDiffuse(Color.LIGHT_GRAY)),
                VertexAttributes.Usage.Position | VertexAttributes.Usage.Normal);
        ModelInstance instance = new ModelInstance(model);
        instance.transform.setToTranslation(x * 2, 0, z * 2);
        instances.add(instance);
    }

    private void GenerateBuildingsAndRoads(int x, int y) {
        // TODO: Генерация простых коробочных зданий и дорог
    }

    private void GenerateSpecialBuildings(int x, int y) {
        // TODO: Генерация специальных объектов (мостов, прикольных штук и т.п.)
    }

    private void SetupCollision() {
        // TODO: Генерация и установка коллизии
        // может эта стадия не понадобится, пока хз
    }

    public ModelCache getCache() {
        return cache;
    }
}
