package com.gentelmen.catwar.map;

import com.badlogic.gdx.assets.AssetManager;
import com.badlogic.gdx.graphics.g3d.Model;
import com.badlogic.gdx.graphics.g3d.ModelInstance;
import com.badlogic.gdx.utils.Array;

/*
 * Генерирует чанки со зданияеми блоками 3 х 3 с разной рандоиной высотой. Высота рандомная в том плане, что это разные
 * модельки домов, ибо у них еще и текстура разная :P
 */
public class BuildingsComposer extends MapComposer {

    // Конструктор, передающий путь до файла с картой
    public BuildingsComposer(AssetManager assetManager) { super("mapdata/mp_data.txt", assetManager); }

    // Возвращает инстанс чанка
    @Override
    public Array<ModelInstance> generate(int x, int z) {
        Array<ModelInstance> instances = new Array<ModelInstance>();
        // Генерация простых коробочных зданий
        if (map[x][z] == 2) {
            for (int i = 0; i < 3; i++) {
                for (int j = 0; j < 3; j++) {
                    // Рандомный выбор модельки здания
                    int id = random.nextInt(3);
                    Model model = assetManager.get("models/buildings.g3dj", Model.class);
                    ModelInstance instance = new ModelInstance(model, model.nodes.get(id).id);
                    // Хитрый расчет размещения одного здания (в блоке 3x3)
                    instance.transform.setToTranslation(x * 5 + i * 1.8f - 2f, 2.5f, z * 5 + j * 1.8f - 2f);
                    instances.add(instance);
                }
            }
        }
        return instances;
    }
}
