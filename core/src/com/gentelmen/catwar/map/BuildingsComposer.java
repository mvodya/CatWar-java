package com.gentelmen.catwar.map;

import com.badlogic.gdx.assets.AssetManager;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.VertexAttributes;
import com.badlogic.gdx.graphics.g3d.Material;
import com.badlogic.gdx.graphics.g3d.Model;
import com.badlogic.gdx.graphics.g3d.ModelInstance;
import com.badlogic.gdx.graphics.g3d.attributes.ColorAttribute;
import com.badlogic.gdx.utils.Array;

public class BuildingsComposer extends MapComposer {

    public BuildingsComposer(AssetManager assetManager) { super("mapdata/mp_data.txt", assetManager); }

    @Override
    public Array<ModelInstance> generate(int x, int z) {
        Array<ModelInstance> instances = new Array<ModelInstance>();
        // TODO: Генерация простых коробочных зданий и дорог
        if (map[x][z] == 2) {
            for (int i = 0; i < 3; i++) {
                for (int j = 0; j < 3; j++) {
                    int id = random.nextInt(3);
                    Model model = assetManager.get("models/buildings.g3dj", Model.class);
                    ModelInstance instance = new ModelInstance(model, model.nodes.get(id).id);
                    instance.transform.setToTranslation(x * 5 + i * 1.8f - 2f, 2.5f, z * 5 + j * 1.8f - 2f);
                    instances.add(instance);
                }
            }
        }
        return instances;
    }
}
