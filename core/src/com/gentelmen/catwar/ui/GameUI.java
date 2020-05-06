package com.gentelmen.catwar.ui;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.math.MathUtils;


public class GameUI extends UI {
    Texture img_health;
    TextureRegion regionlife;

    public GameUI() {
        img_health = new Texture("images/health.png");
        regionlife = new TextureRegion(img_health,25,50); // половинка жизни
    }

    @Override
    public void draw(float delta) {
        boolean halflife = false; // true - если есть только полужизнь
        int lifeX = 0; //координаты полужизни по х
        int lifes = (int)gameScreen.player.getHealth()/2; // колво целых жизней
        if ((int)gameScreen.player.getHealth() % 2 != 0){ halflife = true;} // чек наличия полужизни
        for(int i=0; i < lifes; i++){
            batch.draw(img_health, 50*i, 0); // отрисовка всех целых хп
            lifeX += 50; // для норм вывода положения полужизни
        }
        if (halflife){
            batch.draw(regionlife, lifeX,-10); //отрисовка полужизни при ее наличии
        }
    }
}
