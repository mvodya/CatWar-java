package com.gentelmen.catwar.map;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.VertexAttributes;
import com.badlogic.gdx.graphics.g3d.Material;
import com.badlogic.gdx.graphics.g3d.Model;
import com.badlogic.gdx.graphics.g3d.ModelInstance;
import com.badlogic.gdx.graphics.g3d.attributes.ColorAttribute;
import com.badlogic.gdx.utils.Array;

public class LandscapeComposer extends MapComposer {

    public LandscapeComposer() {
        super("mapdata/mp_buildings_data.txt");
    }

    @Override
    public Array<ModelInstance> generate(int x, int z) {
        Array<ModelInstance> instances = new Array<ModelInstance>();
        // TODO: Генерация ландшафта
        if (map[x][z] == 1 || map[x][z] == 2) {
            Model model = modelBuilder.createBox(5f, 5f, 5f,
                    new Material(ColorAttribute.createDiffuse(new Color(0.35f, 0.35f, 0.35f, 1))),
                    VertexAttributes.Usage.Position | VertexAttributes.Usage.Normal);
            ModelInstance instance = new ModelInstance(model);
            instance.transform.setToTranslation(x * 5, 0, z * 5);
            instances.add(instance);
        }
        if (map[x][z] == 4) {
            Model model = modelBuilder.createBox(5f, 5f, 5f,
                    new Material(ColorAttribute.createDiffuse(new Color(0.29f, 0.35f, 0.52f, 1))),
                    VertexAttributes.Usage.Position | VertexAttributes.Usage.Normal);
            ModelInstance instance = new ModelInstance(model);
            instance.transform.setToTranslation(x * 5, -5, z * 5);
            instances.add(instance);
        }
        return instances;
    }
}
