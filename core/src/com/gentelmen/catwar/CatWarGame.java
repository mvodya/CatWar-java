package com.gentelmen.catwar;

import com.badlogic.gdx.Application;
import com.badlogic.gdx.Game;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.gentelmen.catwar.screens.*;

/**
 * Самый главный класс, занимается переключением окон и прочими важными вещяим (надеюсь)
 */
public class CatWarGame extends Game {
	
	public static AboutScreen aboutScreen;
	public static GameScreen gameScreen;
	public static MenuScreen menuScreen;
	public static SettingsScreen settingsScreen;

	@Override
	public void create () {
		aboutScreen = new AboutScreen(this);
		gameScreen = new GameScreen(this);
		menuScreen = new MenuScreen(this);
		gameScreen.soundManager.sound_menu0.play(0.1f, 1f, 3f);
		settingsScreen = new SettingsScreen(this);

		if (Gdx.app.getType() == Application.ApplicationType.Desktop)
			Gdx.graphics.setWindowedMode(GameConfig.screenWidth, GameConfig.screenHeight);
		setScreen(menuScreen); // TODO: not yet invented :P
	}
	
	@Override
	public void dispose () {

	}
}
