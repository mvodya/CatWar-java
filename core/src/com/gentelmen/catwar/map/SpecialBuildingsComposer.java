package com.gentelmen.catwar.map;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.assets.AssetManager;
import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.graphics.g3d.Model;
import com.badlogic.gdx.graphics.g3d.ModelInstance;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.utils.Array;

public class SpecialBuildingsComposer extends MapComposer {

    public SpecialBuildingsComposer(AssetManager assetManager) { super("mapdata/mp_special.txt", assetManager); }

    @Override
    public Array<ModelInstance> generate(int x, int z) {
        Array<ModelInstance> instances = new Array<ModelInstance>();
        if (map[x][z] == 9) {
            Model model = assetManager.get("models/bridge.g3dj", Model.class);
            ModelInstance instance = new ModelInstance(model);
            instance.transform.setToTranslation(x * 5 + 15, -2.5f, z * 5);
            instances.add(instance);
        }
        if (map[x][z] == 8) {
            Model model = assetManager.get("models/bridge.g3dj", Model.class);
            ModelInstance instance = new ModelInstance(model);
            instance.transform.setToTranslation(x * 5, -2.5f, z * 5 + 15);
            instance.transform.rotate(new Vector3(0, 1, 0), -90);
            instances.add(instance);
        }
        return instances;
    }
}
