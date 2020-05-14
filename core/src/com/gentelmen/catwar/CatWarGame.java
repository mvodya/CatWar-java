package com.gentelmen.catwar;

import com.badlogic.gdx.Application;
import com.badlogic.gdx.Game;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.gentelmen.catwar.screens.BootScreen;
import com.gentelmen.catwar.screens.MenuScreen;
import com.gentelmen.catwar.screens.GameScreen;

/**
 * Самый главный класс, занимается переключением окон и прочими важными вещяим (надеюсь)
 */
public class CatWarGame extends Game {
	
	public static GameScreen gameScreen;

	@Override
	public void create () {
		gameScreen = new GameScreen(this);
		if (Gdx.app.getType() == Application.ApplicationType.Desktop)
			Gdx.graphics.setWindowedMode(GameConfig.screenWidth, GameConfig.screenHeight);
		setScreen(new MenuScreen(this)); // TODO: not yet invented :P
	}
	
	@Override
	public void dispose () {

	}
}
