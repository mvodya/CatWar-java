package com.gentelmen.catwar.map;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.files.FileHandle;

public class GameMapData {
    public int[][] landscape = new int[50][50];
    public int[][] buildings = new int[50][50];

    public void LoadData() {
        FileHandle file = Gdx.files.internal("mapdata/mp_landscape_data.txt");
        String data = file.readString();
        String[] chunks = data.split("[\\s|\\n]");
        int i = 0;
        for (int z = 0; z < 50; z++) {
            for (int x = 0; x < 50; x++) {
                if (chunks[i].isEmpty()) {
                    i++; x--;
                    continue;
                }
                landscape[x][z] = Integer.parseInt(chunks[i]);
                i++;
            }
        }

        file = Gdx.files.internal("mapdata/mp_buildings_data.txt");
        data = file.readString();
        chunks = data.split("[\\s|\\n]");
        i = 0;
        for (int z = 0; z < 50; z++) {
            for (int x = 0; x < 50; x++) {
                if (chunks[i].isEmpty()) {
                    i++; x--;
                    continue;
                }
                buildings[x][z] = Integer.parseInt(chunks[i]);
                i++;
            }
        }
    }
}
