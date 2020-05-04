package com.gentelmen.catwar.ui;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import java.text.DecimalFormat;



public class DebugUI extends UI {
    BitmapFont standartFont;
    CharSequence str, coordinates_camera, test;
    public static final String dec_format = "#0.000"; //Формат вывода координат

    public DebugUI() {
        standartFont = new BitmapFont(Gdx.files.internal("fonts/chava.fnt"), false);
        standartFont.getData().setScale(1);
    }

    @Override
    public void draw(float delta) {
        str = "FPS: " + String.valueOf(1000/(delta*1000));
        coordinates_camera = "camera: " + new DecimalFormat(dec_format).format(gameScreen.camera.position.x) + " " + new DecimalFormat(dec_format).format(gameScreen.camera.position.y) + " " + new DecimalFormat(dec_format).format(gameScreen.camera.position.z);
        standartFont.draw(batch, str, 10, Gdx.graphics.getHeight()-20);
        standartFont.draw(batch, coordinates_camera, Gdx.graphics.getWidth()-300, Gdx.graphics.getHeight()-20);
    }
}
