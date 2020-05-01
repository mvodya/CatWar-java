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

import java.util.Random;

public class GameMap {
    private ModelBuilder modelBuilder;
    private Array<ModelInstance> instances = new Array<ModelInstance>();
    private ModelCache cache;
    private Random random;

    private GameMapData gameMapData;

    public GameMap() {
        // TODO: Подготовка массивов карт
        modelBuilder = new ModelBuilder();
        random = new Random();

        gameMapData = new GameMapData();
        gameMapData.LoadData();
    }

    public void Generate() {
        // TODO: Генерация карты
        for(int z = 0; z < 50; z++) {
            for (int x = 0; x < 50; x++) {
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
        if (gameMapData.landscape[x][z] == 1) {
            //ModelBuilder modelBuilder = new ModelBuilder();
            Model model = modelBuilder.createBox(5f, 5f, 5f,
                    new Material(ColorAttribute.createDiffuse(new Color(0.35f, 0.35f, 0.35f, 1))),
                    VertexAttributes.Usage.Position | VertexAttributes.Usage.Normal);
            ModelInstance instance = new ModelInstance(model);
            instance.transform.setToTranslation(x * 5, 0, z * 5);
            instances.add(instance);
        }
        if (gameMapData.landscape[x][z] == 4) {
            //ModelBuilder modelBuilder = new ModelBuilder();
            Model model = modelBuilder.createBox(5f, 5f, 5f,
                    new Material(ColorAttribute.createDiffuse(new Color(0.29f, 0.35f, 0.52f, 1))),
                    VertexAttributes.Usage.Position | VertexAttributes.Usage.Normal);
            ModelInstance instance = new ModelInstance(model);
            instance.transform.setToTranslation(x * 5, -5, z * 5);
            instances.add(instance);
        }
    }

    private void GenerateBuildingsAndRoads(int x, int z) {
        // TODO: Генерация простых коробочных зданий и дорог
        if (gameMapData.buildings[x][z] == 1) {
            for (int i = 0; i < 3; i++) {
                for (int j = 0; j < 3; j++) {
                    float height = random.nextInt(3) + 1;
                    Model model = modelBuilder.createBox(1f, height, 1f,
                            new Material(ColorAttribute.createDiffuse(new Color(0.55f, 0.55f, 0.55f, 1))),
                            VertexAttributes.Usage.Position | VertexAttributes.Usage.Normal);
                    ModelInstance instance = new ModelInstance(model);
                    instance.transform.setToTranslation(x * 5 + i * 1.8f - 2f, height / 2 + 2.5f, z * 5 + j * 1.8f - 2f);
                    instances.add(instance);
                }
            }
        }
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
}
