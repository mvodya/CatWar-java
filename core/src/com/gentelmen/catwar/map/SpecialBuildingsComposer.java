package com.gentelmen.catwar.map;

import com.badlogic.gdx.assets.AssetManager;
import com.badlogic.gdx.graphics.g3d.Model;
import com.badlogic.gdx.graphics.g3d.ModelInstance;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.utils.Array;
import com.gentelmen.catwar.objects.GameObject;
import com.gentelmen.catwar.objects.NullObject;
import com.gentelmen.catwar.screens.GameScreen;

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

    // Возвращает объекты коллизий
    @Override
    public Array<GameObject> generateCollision(GameScreen gameScreen, int x, int z) {
        Array<GameObject> collision = new Array<GameObject>();
        // Мост
        if (map[x][z] == 9) {
            NullObject object = new NullObject(gameScreen, 10f, new Vector3(x * 5 + 7, 8f, z * 5));
            collision.add(object);
        }
        // Мост с поворотом
        if (map[x][z] == 8) {
            NullObject object = new NullObject(gameScreen, 10f, new Vector3(x * 5, 8f, z * 5 + 7));
            collision.add(object);
        }
        return collision;
    }
}
