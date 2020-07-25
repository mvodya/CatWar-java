package com.gentelmen.catwar.ui;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.math.MathUtils;
import com.gentelmen.catwar.GameConfig;

/**
 * Создание и отрисовка интерфейса игры (GameUI)
 */

public class GameUI extends UI {
    // Текстура для отображения хп
    Texture img_health;
    // Текстура для тотбражения половинок хп
    TextureRegion regionlife;
    // Текстура для паузы
    Texture blackout;
    // Шрифт
    BitmapFont fontpoint, fontpause;
    // Выводимая инфа
    CharSequence inf_points, inf_time, inf_dif, inf_pause, inf_scoreHealth;
    float mincoef;

    public GameUI() {
        // Настройка изображения хп
        img_health = new Texture("images/health.png");
        // Настройка изображения половинки хп
        regionlife = new TextureRegion(img_health, 25, 50);
        // Настройка текстуры для паузы
        blackout = new Texture("images/blackout.png");
        // Настройка шрифта
        fontpoint = new BitmapFont(Gdx.files.internal("fonts/chava.fnt"), false);
        fontpoint.getData().setScale(1);
        fontpause = new BitmapFont(Gdx.files.internal("fonts/chava.fnt"), false);
        fontpause.getData().setScale(5);
    }

    @Override
    public void draw(float delta) {
        // Проверка наличия половинки хп
        boolean halflife = false;
        // Координаты полужизни по х
        int lifeX = 0;
        // Получение числа полных хп
        int lifes = (int) gameScreen.player.getHealth() / 2;
        // Получение и округление времени
        int timegame = MathUtils.round(gameScreen.gameTime);
        // Проверка наличия половинки хп
        if ((int) gameScreen.player.getHealth() % 2 != 0) {
            halflife = true;
        }
        // Формирование строки вывода набранных очков
        inf_points = "Score: " + gameScreen.player.getScore();
        // Формирование строки вывода времени
        if (timegame < 60) {
            // Вывод только секунд
            inf_time = "Game time: " + timegame + "s";
        } else {
            // Вывод и секунд, и минут, при их наличии
            inf_time = "Game time: " + timegame/60 + "m " + timegame%60 + "s";
        }
        // Формирование строки вывода уровня сложности
        switch (GameConfig.difficulty){
            case 0:
                inf_dif = "easy";
                break;
            case 1:
                inf_dif = "normal";
                break;
            case 2:
                inf_dif = "hard";
                break;
        }
        //
        inf_scoreHealth = "Heal: " + gameScreen.player.getScoreHealth() + "/" + GameConfig.maxScoreHealth;
        inf_pause = "pause";
        if(gameScreen.gamePause){
            fontpause.draw(batch, inf_pause, Gdx.graphics.getWidth() / mincoef / 2f - 140, Gdx.graphics.getHeight() / mincoef / 2f);
            batch.draw(blackout, 0, 0, Gdx.graphics.getWidth() / mincoef, Gdx.graphics.getHeight() / mincoef);
            //System.out.println();
        } else {
            // Отрисовка набранных очков
            fontpoint.draw(batch, inf_points, 5, 50);
            // Отрисовка инфы о времени
            fontpoint.draw(batch, inf_time, 5, 70);
            // Отрисовка количества отхилок
            fontpoint.draw(batch,inf_scoreHealth,5,90);
            // Отрисовка инфы о уровне сложности
            fontpoint.draw(batch,inf_dif,5,110);
            // Цикл отрисовки целых хп
            for (int i = 0; i < lifes; i++) {
                batch.draw(img_health, 50 * i, 0);
                // Получение координат для вывода половинки хп
                lifeX += 50;
            }
            // Отрисовка половинки хп при ее наличии
            if (halflife) {
                batch.draw(regionlife, lifeX, -10);
            }
        }
    }

    @Override
    public void resize(int width, int height) {
        // Рассчитываем коэффициент для масштабирование по вертикали
        float koefX = (float) width/640;
        // Рассчитываем коэффициент для масштабирование по горизонтали
        float koefY = (float) height/480;
        // Находим меньший из этих коэффициентов
        mincoef = koefX > koefY ? koefY : koefX;
        // Отрисовываем окно в соответствии с изменениями размера окна
        batch.getProjectionMatrix().setToOrtho2D(0, 0, width/mincoef, height/mincoef);
    }
}
