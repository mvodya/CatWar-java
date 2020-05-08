package com.gentelmen.catwar;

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


	@Override
	public void create () {
		Gdx.graphics.setWindowedMode(GameConfig.screenWidth, GameConfig.screenHeight);
		setScreen(new GameScreen(this)); // TODO: not yet invented :P
	}
	
	@Override
	public void dispose () {

	}
}
