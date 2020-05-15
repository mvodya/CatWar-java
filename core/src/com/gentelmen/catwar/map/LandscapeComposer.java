package com.gentelmen.catwar.map;

import com.badlogic.gdx.assets.AssetManager;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.VertexAttributes;
import com.badlogic.gdx.graphics.g3d.Material;
import com.badlogic.gdx.graphics.g3d.Model;
import com.badlogic.gdx.graphics.g3d.ModelInstance;
import com.badlogic.gdx.graphics.g3d.attributes.ColorAttribute;
import com.badlogic.gdx.utils.Array;
import com.gentelmen.catwar.GameConfig;


/*
 * Генерирует ландшафт (бетон, воду), а так же дорогу. Дорога - это заранее подготовленный пакет моделек, который
 * хитро выбирается, в зависимости от окружающих чанков.
 */
public class LandscapeComposer extends MapComposer {

    // Конструктор, передающий путь до файла с картой
    public LandscapeComposer(AssetManager assetManager) { super("mapdata/mp_data.txt", assetManager); }

    // Возвращает инстанс чанка
    @Override
    public Array<ModelInstance> generate(int x, int z) {
        Array<ModelInstance> instances = new Array<ModelInstance>();
        // Генерация ландшафта (пустой, со зданиями или с дорогой)
        if (map[x][z] == 1 || map[x][z] == 2 || map[x][z] == 5) {
            Model model = modelBuilder.createBox(5f, 5f, 5f,
                    new Material(ColorAttribute.createDiffuse(new Color(0.35f, 0.35f, 0.35f, 1))),
                    VertexAttributes.Usage.Position | VertexAttributes.Usage.Normal);
            ModelInstance instance = new ModelInstance(model);
            // Размещение
            instance.transform.setToTranslation(x * 5, 0, z * 5);
            instances.add(instance);
        }
        // Генерация чанка с водой
        if (map[x][z] == 4) {
            Model model = modelBuilder.createBox(5f, 5f, 5f,
                    new Material(ColorAttribute.createDiffuse(new Color(0.29f, 0.35f, 0.52f, 1))),
                    VertexAttributes.Usage.Position | VertexAttributes.Usage.Normal);
            ModelInstance instance = new ModelInstance(model);
            // Размещение
            instance.transform.setToTranslation(x * 5, -5, z * 5);
            instances.add(instance);
        }
        // Генерация дороги
        if (map[x][z] == 5) {
            int id = 0;
            int mapsize = GameConfig.mapSize;
            boolean up, right, down, left;
            right = map[(x + 1) % mapsize][z] == 5;
            down = map[x][(z + 1) % mapsize] == 5;
            left = map[(x - 1) % mapsize][z] == 5;
            up = map[x][(z - 1) % mapsize] == 5;

            // Выболр по одной точке
            if(left || right) id = 2;
            if(up || down) id = 1;

            // Выбор по двум точкам
            if (down && right) id = 5;
            if (down && left) id = 4;
            if (up && right) id = 6;
            if (up && left) id = 3;

            // Выбор по трем точкам
            if (up && down && right) id = 10;
            if (up && down && left) id = 8;
            if (left && right && up) id = 7;
            if (left && right && down) id = 9;

            // Выбор по четырем точками
            if (up && down && left && right) id = 0;

            Model model = assetManager.get("models/roads.g3dj", Model.class);
            ModelInstance instance = new ModelInstance(model, model.nodes.get(id).id);
            // Размещение
            instance.transform.setToTranslation(x * 5, 2.55f, z * 5);
            instances.add(instance);
        }
        return instances;
    }
}
