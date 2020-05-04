package com.gentelmen.catwar.ui;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.BitmapFont;

public class DebugUI extends UI {
    BitmapFont standartFont;
    CharSequence str;

    public DebugUI() {
        standartFont = new BitmapFont(Gdx.files.internal("fonts/chava.fnt"), false);
        standartFont.getData().setScale(1);
    }

    @Override
    public void draw(float delta) {
        str = "FPS: " + String.valueOf(1000/(delta*1000));
        standartFont.draw(batch, str, 10, Gdx.graphics.getHeight()-20);
    }
}
