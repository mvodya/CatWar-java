package com.gentelmen.catwar;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.Screen;
import com.gentelmen.catwar.screens.BootScreen;
import com.gentelmen.catwar.screens.MenuScreen;
import com.gentelmen.catwar.screens.GameScreen;

/**
 * The most important class, engaged in switching screens and other important matters (probably)
 */
public class CatWarGame extends Game {
	/* Instances of the window that can be displayed in the game */
	Screen bootScreen;
	Screen menuScreen;
	Screen gameScreen;

	@Override
	public void create () {
		// Create screens instances
		bootScreen = new BootScreen();
		menuScreen = new MenuScreen();
		gameScreen = new GameScreen();

		setScreen(gameScreen); // TODO: not yet invented :P
	}

	@Override
	public void render () {
	}
	
	@Override
	public void dispose () {
		bootScreen.dispose();
		menuScreen.dispose();
		gameScreen.dispose();
	}
}
