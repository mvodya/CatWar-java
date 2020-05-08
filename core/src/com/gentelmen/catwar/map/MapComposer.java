package com.gentelmen.catwar.map;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.assets.AssetManager;
import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.graphics.g3d.ModelInstance;
import com.badlogic.gdx.graphics.g3d.utils.ModelBuilder;
import com.badlogic.gdx.utils.Array;
import com.gentelmen.catwar.GameConfig;
import com.gentelmen.catwar.screens.GameScreen;

import java.util.Random;

public class MapComposer {
    protected String dataFilePath;
    protected ModelBuilder modelBuilder;
    protected Random random;
    protected AssetManager assetManager;

    protected int[][] map;

    public MapComposer(String file, AssetManager assetManager) {
        dataFilePath = file;
        modelBuilder = new ModelBuilder();
        random = new Random();
        this.assetManager = assetManager;
        load();
    }

    protected void load() {
        map= new int[GameConfig.mapSize][GameConfig.mapSize];

        FileHandle file = Gdx.files.internal(dataFilePath);
        String data = file.readString();
        String[] chunks = data.split("[\\s|\\n]");

        int i = 0;
        for (int z = 0; z < GameConfig.mapSize; z++) {
            for (int x = 0; x < GameConfig.mapSize; x++) {
                if (chunks[i].isEmpty()) {
                    i++; x--;
                    continue;
                }
                map[x][z] = Integer.parseInt(chunks[i]);
                i++;
            }
        }
    }

    public Array<ModelInstance> generate(int x, int z) { return null; }
}
