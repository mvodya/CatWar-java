package com.gentelmen.catwar.map;

import com.badlogic.gdx.assets.AssetManager;
import com.badlogic.gdx.graphics.g3d.Model;
import com.badlogic.gdx.graphics.g3d.ModelInstance;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.utils.Array;

/*
 * Генерирует специальные модельки, здания, мосты. По сути вся задача состоит в том, чтобы выбрать модель (на основании
 * id в карте) и загрузить в инстанс.
 */
public class SpecialBuildingsComposer extends MapComposer {

    // Конструктор, передающий путь до файла с картой
    public SpecialBuildingsComposer(AssetManager assetManager) { super("mapdata/mp_special.txt", assetManager); }

    // Возвращает инстанс чанка
    @Override
    public Array<ModelInstance> generate(int x, int z) {
        Array<ModelInstance> instances = new Array<ModelInstance>();
        // Мост
        if (map[x][z] == 9) {
            Model model = assetManager.get("models/bridge.g3dj", Model.class);
            ModelInstance instance = new ModelInstance(model);
            // Размещение
            instance.transform.setToTranslation(x * 5 + 15, -2.5f, z * 5);
            instances.add(instance);
        }
        // Мост с поворотом
        if (map[x][z] == 8) {
            Model model = assetManager.get("models/bridge.g3dj", Model.class);
            ModelInstance instance = new ModelInstance(model);
            // Размещение
            instance.transform.setToTranslation(x * 5, -2.5f, z * 5 + 15);
            // Поворот
            instance.transform.rotate(new Vector3(0, 1, 0), -90);
            instances.add(instance);
        }
        return instances;
    }
}
