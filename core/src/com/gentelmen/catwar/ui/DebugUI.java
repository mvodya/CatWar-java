package com.gentelmen.catwar.ui;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.gentelmen.catwar.GameConfig;


public class DebugUI extends UI {
    BitmapFont standartFont, smallFont;
    CharSequence fps, inf_fps, coordinates_camera, coordinates_player, inf_health, vsync, inf_monitor, max_fps, num_obj, inf_map,
    version, last_commit, inf_enemy, speed, help;
    Texture img_cat;
    private static final int left_position_x = 5;
    float mincoef, last_pos_x = 10, last_pos_z = 10, tick = 2, last_speed = 0;

    public DebugUI() {
        standartFont = new BitmapFont(Gdx.files.internal("fonts/chava.fnt"), false);
        smallFont = new BitmapFont(Gdx.files.internal("fonts/chava.fnt"), false);
        standartFont.getData().setScale(1);
        smallFont.getData().setScale((float)0.5);
        img_cat = new Texture("images/cat.png");
    }

    @Override
    public void draw(float delta) {
        mincoef = Math.max(Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
        fps = "FPS:  " + Gdx.graphics.getFramesPerSecond() + "    "
                + delta * 1000;
        inf_fps = "FPS         ms";
        coordinates_camera = "camera: "
                + Math.round(gameScreen.camera.position.x * 100)/100f + " "
                + Math.round(gameScreen.camera.position.y * 100)/100f + " "
                + Math.round(gameScreen.camera.position.z * 100)/100f;
        coordinates_player = "player: "
                + Math.round(gameScreen.player.getPosition().x * 100)/100f + " "
                + Math.round(gameScreen.player.getPosition().y * 100)/100f + " "
                + Math.round(gameScreen.player.getPosition().z * 100)/100f;
        inf_health = "health: " + gameScreen.player.getHealth() + "/" + gameScreen.player.getMaxHealth();
        vsync = "vsync ";
        inf_monitor = "Screen: " + Gdx.graphics.getWidth()+ "x" + Gdx.graphics.getHeight();
        max_fps = "max fps " ;
        num_obj = "Num objects: " + gameScreen.gameObjects.size;
        inf_map = "Num instances:  " + gameMap.getSizeInstances() + " Size: " + GameConfig.mapSize + "x" + GameConfig.mapSize;
        version = "Version: " + GameConfig.gameVersion;
        last_commit = "Last commit: " + GameConfig.gameGitInfo;
        inf_enemy = "Num enemies: " + gameScreen.spawnCoordinator.trishipCount;
        if(tick % 2 == 0) {
            last_pos_x = gameScreen.player.getPosition().x;
            last_pos_z = gameScreen.player.getPosition().z;
            tick++;
        }
        else {
            last_speed = Math.round((Math.sqrt(Math.pow(gameScreen.player.getPosition().x - last_pos_x, 2) + Math.pow(gameScreen.player.getPosition().z - last_pos_z, 2)) / delta) * 100) / 100f;;
            //speed = "Speed " + last_speed;
            tick = 2;
        }
        speed = "Speed " + last_speed;
        help = "F6/F7 - damage/heal\n"
                + "F12 - debugUI ON/OFF\n"
                + "Rctrl - resurrection\n"
                + "F11 - Fullscreen";
        standartFont.draw(batch, fps, left_position_x, Gdx.graphics.getHeight()-20);
        smallFont.draw(batch, inf_fps, 60, Gdx.graphics.getHeight() - 10);
        standartFont.draw(batch, coordinates_camera, Gdx.graphics.getWidth() - 250, Gdx.graphics.getHeight()-20);
        standartFont.draw(batch, coordinates_player, Gdx.graphics.getWidth() - 250, Gdx.graphics.getHeight()-40);
        standartFont.draw(batch, inf_health, left_position_x, Gdx.graphics.getHeight()/16);
        //standartFont.draw(batch, vsync, 10, Gdx.graphics.getHeight()-40);
        standartFont.draw(batch, inf_monitor, left_position_x, Gdx.graphics.getHeight()-60);
        //standartFont.draw(batch, max_fps, Gdx.graphics.getWidth() - 280, Gdx.graphics.getHeight()/10);
        standartFont.draw(batch, num_obj, left_position_x, Gdx.graphics.getHeight()-80);
        standartFont.draw(batch, inf_map, left_position_x, Gdx.graphics.getHeight()-100);
        standartFont.draw(batch, version, Gdx.graphics.getWidth() - 250, Gdx.graphics.getHeight()/15);
        batch.draw(img_cat, Gdx.graphics.getWidth() - 70, Gdx.graphics.getHeight()/20 - 10, mincoef/18, mincoef/19);
        standartFont.draw(batch, last_commit, Gdx.graphics.getWidth() - 250, Gdx.graphics.getHeight()/28);
        standartFont.draw(batch, inf_enemy, left_position_x, Gdx.graphics.getHeight()-120);
        standartFont.draw(batch, speed, left_position_x, Gdx.graphics.getHeight()-140);
        standartFont.draw(batch, help, left_position_x, Gdx.graphics.getHeight()-160);
    }

    public float imageSize(float width, float height){
        float mincoef = width > height ? width : height;
        return mincoef;
    }

    public void debugPrint(String message){
        CharSequence printMess;
        printMess = "message " + message;
        standartFont.draw(batch, printMess, 320, 400);
    }

    public void debugPrint(String message, float pos_x, float pos_y){
        CharSequence printMess;
        printMess = message;
        standartFont.draw(batch, printMess, pos_x, pos_y);
    }
}
