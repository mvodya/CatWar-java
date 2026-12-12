package com.gentelmen.catwar.desktop;

import com.badlogic.gdx.backends.lwjgl3.Lwjgl3Application;
import com.badlogic.gdx.backends.lwjgl3.Lwjgl3ApplicationConfiguration;
import com.gentelmen.catwar.CatWarGame;
import com.gentelmen.catwar.GameConfig;

public class DesktopLauncher {
	public static void main (String[] arg) {
		System.out.println(GameConfig.gameVersion + " / " + GameConfig.gameGitInfo);
		Lwjgl3ApplicationConfiguration config = new Lwjgl3ApplicationConfiguration();
		config.setTitle("Cat WAR");
		config.setWindowedMode(GameConfig.screenWidth, GameConfig.screenHeight);
		new Lwjgl3Application(new CatWarGame(), config);
	}
}
