package com.gentelmen.catwar;

import com.badlogic.gdx.Application;
import com.badlogic.gdx.Game;
import com.badlogic.gdx.Gdx;
import com.gentelmen.catwar.screens.*;

/**
 * Самый главный класс, занимается переключением окон и прочими важными вещяим (надеюсь)
 */
public class CatWarGame extends Game {

	public static BootScreen bootScreen;
	public static AboutScreen aboutScreen;
	public static GameScreen gameScreen;
	public static MenuScreen menuScreen;
	public static SettingsScreen settingsScreen;

	@Override
	public void create () {
		// Включение логов
		Gdx.app.setLogLevel(Application.LOG_INFO);
		// Регистрация онлайн сессии
		OnlineManager.registerSession();
		// Ждем, пока сессия будет готова
		while (OnlineManager.isLoadComplete()) {}

		aboutScreen = new AboutScreen(this);
		gameScreen = new GameScreen(this);
		menuScreen = new MenuScreen(this);
		settingsScreen = new SettingsScreen(this);
		bootScreen = new BootScreen(this);

		if (Gdx.app.getType() == Application.ApplicationType.Desktop)
			Gdx.graphics.setWindowedMode(GameConfig.screenWidth, GameConfig.screenHeight);

		if (GameConfig.showBootlogo)
			setScreen(bootScreen);
		else
			setScreen(menuScreen);
	}
	
	@Override
	public void dispose () {

	}
}
