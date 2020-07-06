package com.gentelmen.catwar.map;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.assets.AssetManager;
import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.graphics.g3d.ModelInstance;
import com.badlogic.gdx.graphics.g3d.utils.ModelBuilder;
import com.badlogic.gdx.utils.Array;
import com.gentelmen.catwar.GameConfig;
import com.gentelmen.catwar.objects.GameObject;
import com.gentelmen.catwar.screens.GameScreen;

import java.util.Random;

/*
 * Родителльский класс, используемый для создания генераторов на карте. Генератор читает файл (чанки в нем) и для каждой
 * запрошенной точки возвращает инстанс.
 */
public abstract class MapComposer {
    protected String dataFilePath;
    protected ModelBuilder modelBuilder;
    protected Random random;
    protected AssetManager assetManager;

    // Массив карты чанков (загружается из файла)
    public int[][] map;

    public MapComposer(String file, AssetManager assetManager) {
        dataFilePath = file;
        modelBuilder = new ModelBuilder();
        random = new Random();
        this.assetManager = assetManager;
        // Чтение и загрузка файла карты
        load();
    }

    // Чтение и загрузка файла карты
    protected void load() {
        // Создания массива карты
        map = new int[GameConfig.mapSize][GameConfig.mapSize];

        // Чтение файла
        FileHandle file = Gdx.files.internal(dataFilePath);
        String data = file.readString();
        String[] chunks = data.split("[\\s|\\n]");

        int i = 0;
        // Чтение чанков
        for (int z = 0; z < GameConfig.mapSize; z++) {
            for (int x = 0; x < GameConfig.mapSize; x++) {
                if (chunks[i].isEmpty()) {
                    i++; x--;
                    continue;
                }
                // Запись чанка
                map[x][z] = Integer.parseInt(chunks[i]);
                i++;
            }
        }
    }

    // Возвращает инстанс чанка (определяется уже у наследников)
    public Array<ModelInstance> generate(int x, int z) { return null; }

    // Возвращает объекты коллизий
    public Array<GameObject> generateCollision(GameScreen gameScreen, int x, int z) { return null; }
}
