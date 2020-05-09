package com.gentelmen.catwar.ui;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.math.MathUtils;

public class GameUI extends UI {
    Texture img_health;
    TextureRegion regionlife;
    BitmapFont fontpoint;
    CharSequence inf_points, inf_time;
    Sprite sprite;

    public GameUI() {
        img_health = new Texture("images/health.png");
        regionlife = new TextureRegion(img_health, 25, 50); // половинка жизни
        fontpoint = new BitmapFont(Gdx.files.internal("fonts/chava.fnt"), false);
        fontpoint.getData().setScale(1);
        sprite = new Sprite(img_health);
    }

    @Override
    public void draw(float delta) {
        boolean halflife = false;                                       // true - если есть только полужизнь
        int lifeX = 0;                                                  // координаты полужизни по х
        int lifes = (int) gameScreen.player.getHealth() / 2;            // колво целых жизней
        int timegame = MathUtils.round(gameScreen.gameTime); // время
        if ((int) gameScreen.player.getHealth() % 2 != 0) {             // чек наличия полужизни
            halflife = true;
        }
        for (int i = 0; i < lifes; i++) {
            batch.draw(img_health, 50 * i, 0);                    // отрисовка всех целых хп
            lifeX += 50;                                                // для норм вывода положения полужизни
        }
        if (halflife) {
            batch.draw(regionlife, lifeX, -10);                      // отрисовка полужизни при ее наличии
        }
        inf_points = "Score: " + gameScreen.player.getScore();
        if(timegame < 60) {
            inf_time = "Game time: " + timegame + "s";
        } else{
            inf_time = "Game time: " + timegame/60 + "m " + timegame%60 + "s";
        }
        fontpoint.draw(batch, inf_points, 5, 50);
        fontpoint.draw(batch, inf_time, 5, 70);
    }

    @Override
    public void resize(int width, int height) {
        float koefX = (float) width/640;                                // расчитывем коэффициент
        float koefY = (float) height/480;                               // для нормального изменения размера жизней и другого
        float mincoef = koefX > koefY ? koefY : koefX;                  // берем меньший коэффицинет
        batch.getProjectionMatrix().setToOrtho2D(0, 0, width/mincoef, height/mincoef);
    }
}
