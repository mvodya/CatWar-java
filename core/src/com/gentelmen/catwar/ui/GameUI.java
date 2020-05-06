package com.gentelmen.catwar.ui;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.graphics.g2d.TextureRegion;

public class GameUI extends UI {
    Texture img_health;
    TextureRegion regionlife;
    BitmapFont fontpoint;
    CharSequence inf_points;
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
        boolean halflife = false; // true - если есть только полужизнь
        int lifeX = 0; //координаты полужизни по х
        int lifes = (int) gameScreen.player.getHealth() / 2; // колво целых жизней
        if ((int) gameScreen.player.getHealth() % 2 != 0) {
            halflife = true;
        } // чек наличия полужизни
        for (int i = 0; i < lifes; i++) {
            batch.draw(img_health, 50 * i, 0); // отрисовка всех целых хп
            lifeX += 50; // для норм вывода положения полужизни
        }
        if (halflife) {
            batch.draw(regionlife, lifeX, -10); //отрисовка полужизни при ее наличии
        }
        // TODO rescale
        // TODO resize
        //System.out.println(Gdx.graphics.getHeight()+" " + Gdx.graphics.getWidth()); // monitor for Danil
        inf_points = "points " + gameScreen.player.getScore();
        fontpoint.draw(batch, inf_points, 5, 50);
    }

    @Override
    public void resize(int width, int height) {
        batch.getProjectionMatrix().setToOrtho2D(0, 0, width, height);
    }
}
