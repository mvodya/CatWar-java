package com.gentelmen.catwar;

import com.badlogic.gdx.Application;
import com.badlogic.gdx.Game;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g3d.Model;
import com.gentelmen.catwar.screens.*;
import com.gentelmen.catwar.ui.HatRenderer;

/**
 * Самый главный класс, занимается переключением окон и прочими важными вещяим (надеюсь)
 */
public class CatWarGame extends Game {

	private HatRenderer hatRenderer;
	public static BootScreen bootScreen;
	public static AboutScreen aboutScreen;
	public static GameScreen gameScreen;
	public static MenuScreen menuScreen;
	public static SettingsScreen settingsScreen;
	public static EndScreen endScreen;

	@Override
	public void create () {
		// Включение логов
		Gdx.app.setLogLevel(Application.LOG_INFO);
		// Регистрация онлайн сессии
		OnlineManager.registerSession();

		gameScreen = new GameScreen(this);
		// Инициализация джентельменской шляпы для заставки и титров
		hatRenderer = new HatRenderer(gameScreen.assetManager.get("models/gentlemen-hat.g3dj", Model.class));
		aboutScreen = new AboutScreen(this, hatRenderer);
		menuScreen = new MenuScreen(this);
		settingsScreen = new SettingsScreen(this);
		bootScreen = new BootScreen(this, hatRenderer);
		endScreen = new EndScreen(this);

		if (Gdx.app.getType() == Application.ApplicationType.Desktop)
			Gdx.graphics.setWindowedMode(GameConfig.screenWidth, GameConfig.screenHeight);

		if (GameConfig.showBootlogo)
			setScreen(bootScreen);
		else
			setScreen(menuScreen);
	}
	
	@Override
	public void dispose () {
		aboutScreen.dispose();
		bootScreen.dispose();
		hatRenderer.dispose();
	}
}
