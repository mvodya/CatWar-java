package com.gentelmen.catwar.ui;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.BitmapFont;

public class DebugUI extends UI {
    BitmapFont standartFont;
    CharSequence str, coordinates_camera, coordinates_player, inf_health, vsync, inf_monitor, max_fps, num_obj;

    public DebugUI() {
        standartFont = new BitmapFont(Gdx.files.internal("fonts/chava.fnt"), false);
        standartFont.getData().setScale(1);
    }

    @Override
    public void draw(float delta) {
        str = "FPS: " + Math.round(Float.parseFloat(String.valueOf(1000/(delta*1000)))*1000)/1000f;
        coordinates_camera = "camera: "
                + Math.round(gameScreen.camera.position.x * 1000)/1000f + " "
                + Math.round(gameScreen.camera.position.y * 1000)/1000f + " "
                + Math.round(gameScreen.camera.position.z * 1000)/1000f;
        coordinates_player = "player: "
                + Math.round(gameScreen.player.getPosition().x * 1000)/1000f + " "
                + Math.round(gameScreen.player.getPosition().y * 1000)/1000f + " "
                + Math.round(gameScreen.player.getPosition().z * 1000)/1000f;
        inf_health = "health: " + gameScreen.player.getHealth() + "/" + gameScreen.player.getMaxHealth();
        vsync = "vsync " + Gdx.graphics.getRawDeltaTime() + " " + Gdx.app.getGraphics().getMonitors();
        inf_monitor = "Screen: " + Gdx.graphics.getWidth()+ "x" + Gdx.graphics.getHeight();
        max_fps = "max fps " ;
        num_obj = "num " + gameScreen.gameObjects.size;
        standartFont.draw(batch, str, 10, Gdx.graphics.getHeight()-20);
        standartFont.draw(batch, coordinates_camera, Gdx.graphics.getWidth() - 280, Gdx.graphics.getHeight()-20);
        standartFont.draw(batch, coordinates_player, Gdx.graphics.getWidth() - 280, Gdx.graphics.getHeight()-40);
        standartFont.draw(batch, inf_health, 10, Gdx.graphics.getHeight()/16);
        //standartFont.draw(batch, vsync, 10, Gdx.graphics.getHeight()-40);
        standartFont.draw(batch, inf_monitor, 10, Gdx.graphics.getHeight()-60);
        //standartFont.draw(batch, max_fps, Gdx.graphics.getWidth() - 280, Gdx.graphics.getHeight()/10);
        standartFont.draw(batch, num_obj, 10, Gdx.graphics.getHeight()-80);
    }

    public void debugPrint(String message){
        CharSequence printMess;
        printMess = message;
        standartFont.draw(batch, printMess, Gdx.graphics.getWidth() - 280, Gdx.graphics.getHeight()/10);
    }

    public void debugPrint(String message, float pos_x, float pos_y){
        CharSequence printMess;
        printMess = message;
        standartFont.draw(batch, printMess, pos_x, pos_y);
    }
}
