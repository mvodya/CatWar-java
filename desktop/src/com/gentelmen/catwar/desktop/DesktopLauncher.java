package com.gentelmen.catwar.desktop;

import com.badlogic.gdx.backends.lwjgl.LwjglApplication;
import com.badlogic.gdx.backends.lwjgl.LwjglApplicationConfiguration;
import com.gentelmen.catwar.CatWarGame;
import com.gentelmen.catwar.GameConfig;

public class DesktopLauncher {
	public static void main (String[] arg) {
		System.out.println(GameConfig.gameVersion + " / " + GameConfig.gameGitInfo);
		LwjglApplicationConfiguration config = new LwjglApplicationConfiguration();
		config.height = GameConfig.screenHeight;
		config.width = GameConfig.screenWidth;
		new LwjglApplication(new CatWarGame(), config);
	}
}
