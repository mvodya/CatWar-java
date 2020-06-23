package com.gentelmen.catwar.ui;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.gentelmen.catwar.GameConfig;

/**
 * Создание и отрисовка интерфейса игрового отладчика(DebugUI)
 */

public class DebugUI extends UI {
    // Шрифт
    BitmapFont standartFont, smallFont;
    // Строки, которые выводяться на экран
    CharSequence fps, inf_fps, coordinates_camera, coordinates_player, inf_health, inf_screen, num_obj, inf_map,
    version, last_commit, inf_enemy, speed, help;
    // Картинка CatWar
    Texture img_cat;
    // Координата по X для вывода строк с левой стороны ¯\_(ツ)_/¯
    private static final int left_position_x = 5;
    // Для выравнивания картинки img_cat
    float mincoef;
    // Для вывода скорости игрока
    float last_pos_x = 10, last_pos_z = 10, tick = 2, last_speed = 0;

    public DebugUI() {
        // Настройка  стиля шрифтов
        standartFont = new BitmapFont(Gdx.files.internal("fonts/chava.fnt"), false);
        smallFont = new BitmapFont(Gdx.files.internal("fonts/chava.fnt"), false);
        // Настройка размера шрифтов
        standartFont.getData().setScale(1);
        smallFont.getData().setScale((float)0.5);
        // Подключение картинки
        img_cat = new Texture("images/cat.png");
    }

    // Отрисовка интерфейса игрового отладчика(DebugUI)
    @Override
    public void draw(float delta) {
        // Получение коэффициента для масштабирования изображения
        mincoef = Math.max(Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
        // Формирование строки вывода FPS
        fps = "FPS:  " + Gdx.graphics.getFramesPerSecond() + "    "
                + delta * 1000;
        inf_fps = "FPS          ms";
        // Формирование строки вывода координат камеры
        coordinates_camera = "camera: "
                + Math.round(gameScreen.camera.position.x * 100)/100f + " "
                + Math.round(gameScreen.camera.position.y * 100)/100f + " "
                + Math.round(gameScreen.camera.position.z * 100)/100f;
        // Формирование строки вывода координат камеры
        coordinates_player = "player: "
                + Math.round(gameScreen.player.getPosition().x * 100)/100f + " "
                + Math.round(gameScreen.player.getPosition().y * 100)/100f + " "
                + Math.round(gameScreen.player.getPosition().z * 100)/100f;
        // Формирование строки вывода здоровья игрока
        inf_health = "health: " + gameScreen.player.getHealth() + "/" + gameScreen.player.getMaxHealth();
        // Формирование строки о информации экрана(screen)
        inf_screen = "Screen: " + Gdx.graphics.getWidth()+ "x" + Gdx.graphics.getHeight();
        // Формирование строки для вывода количества объектов на экране
        num_obj = "Num objects: " + gameScreen.gameObjects.size + gameScreen.gameFXs.size;
        // Формирование строки для вывода Instances и размера карты
        inf_map = "Num instances:  " + gameMap.getSizeInstances() + " Size: " + GameConfig.mapSize + "x" + GameConfig.mapSize;
        // Формирование строки о версии игры
        version = "Version: " + GameConfig.gameVersion;
        // Формирование строки о последнем commit(коммите)
        last_commit = "Last commit: " + GameConfig.gameGitInfo;
        // Формирование строки о количестве врагов(triship)
        inf_enemy = "Num enemies: " + gameScreen.spawnCoordinator.trishipCount + " + " + gameScreen.spawnCoordinator.megacatCount;
        // Расчет скорости корабля
        if(tick % 2 == 0) {
            // Каждый второй кадр
            // Получаем положение игрока
            last_pos_x = gameScreen.player.getPosition().x;
            last_pos_z = gameScreen.player.getPosition().z;
            tick++;
        }
        else {
            // Находим пройденное расстояние, используя формулу расстояния вектора. S = Sqrt((x1^2 - x0^2) + (y1^2 - y0^2))
            // Найденное расстояние делим на прошедшее время. V = S/delta
            last_speed = Math.round((Math.sqrt(Math.pow(gameScreen.player.getPosition().x - last_pos_x, 2) + Math.pow(gameScreen.player.getPosition().z - last_pos_z, 2)) / delta) * 100) / 100f;;
            tick = 2;
        }
        // Формирование строки о скорости игрока
        speed = "Speed " + last_speed;
        // Формирование строки вывода кнопок для дебага
        help = "F6/F7 - damage/heal\n"
                + "F12 - debugUI ON/OFF\n"
                + "Rctrl - resurrection\n"
                + "F11 - Fullscreen";
        // Отрисовка fps
        standartFont.draw(batch, fps, left_position_x, Gdx.graphics.getHeight()-20);
        // Отрисовка надписей над fps
        smallFont.draw(batch, inf_fps, 60, Gdx.graphics.getHeight() - 10);
        // Отрисовка координат камеры
        standartFont.draw(batch, coordinates_camera, Gdx.graphics.getWidth() - 250, Gdx.graphics.getHeight()-20);
        // Отрисовка координат игрока
        standartFont.draw(batch, coordinates_player, Gdx.graphics.getWidth() - 250, Gdx.graphics.getHeight()-40);
        // Отрисовка здоровья игрока
        standartFont.draw(batch, inf_health, left_position_x, Gdx.graphics.getHeight()/16);
        // Отрисовка информации о экране
        standartFont.draw(batch, inf_screen, left_position_x, Gdx.graphics.getHeight()-60);
        // Отрисовка количества объектов на экране
        standartFont.draw(batch, num_obj, left_position_x, Gdx.graphics.getHeight()-80);
        // Отрисовка информации о карте
        standartFont.draw(batch, inf_map, left_position_x, Gdx.graphics.getHeight()-100);
        // Отрисовка версии игры
        standartFont.draw(batch, version, Gdx.graphics.getWidth() - 250, Gdx.graphics.getHeight()/15);
        // Отрисовка картинки
        batch.draw(img_cat, Gdx.graphics.getWidth() - 70, Gdx.graphics.getHeight()/20 - 10, mincoef/18, mincoef/19);
        // Вывод информации о последнем коммите
        standartFont.draw(batch, last_commit, Gdx.graphics.getWidth() - 250, Gdx.graphics.getHeight()/28);
        // Отрисовка количества врагов
        standartFont.draw(batch, inf_enemy, left_position_x, Gdx.graphics.getHeight()-120);
        // Отрисовка скорости игрока
        standartFont.draw(batch, speed, left_position_x, Gdx.graphics.getHeight()-140);
        // Отрисовка кнопок для дебага
        standartFont.draw(batch, help, left_position_x, Gdx.graphics.getHeight()-160);
    }
}
