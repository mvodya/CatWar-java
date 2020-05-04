package com.gentelmen.catwar.objects.entity;

import com.badlogic.gdx.Input;
import com.badlogic.gdx.InputProcessor;
import com.badlogic.gdx.math.Vector3;
import com.gentelmen.catwar.screens.GameScreen;

public class Player extends Triship implements InputProcessor {
    boolean moveUp = false;
    boolean moveLeft = false;
    boolean moveDown = false;
    boolean moveRight = false;

    public Player(GameScreen gameScreen) {
        super(gameScreen, 6);
    }

    @Override
    public boolean tick(float delta) {
        Vector3 position = getPosition();

        if (moveUp) {
            position.x -= delta * 5;
            position.z -= delta * 5;
        }
        if (moveDown) {
            position.x += delta * 5;
            position.z += delta * 5;
        }
        if (moveRight) {
            position.x += delta * 5;
            position.z -= delta * 5;
        }
        if (moveLeft) {
            position.x -= delta * 5;
            position.z += delta * 5;
        }

        instance.transform.setToTranslation(position);

        return super.tick(delta);
    }

    @Override
    public void dispose() {
        super.dispose();
    }

    @Override
    public void setup() {
        super.setup();
    }

    @Override
    public boolean keyDown(int keycode) {
        switch (keycode) {
            case Input.Keys.W:
                moveUp = true;
                break;
            case Input.Keys.A:
                moveLeft = true;
                break;
            case Input.Keys.S:
                moveDown = true;
                break;
            case Input.Keys.D:
                moveRight = true;
                break;
            case Input.Keys.F12:
                gameScreen.debugMode = !gameScreen.debugMode;
                break;
        }

        return true;
    }

    @Override
    public boolean keyUp(int keycode) {
        switch (keycode) {
            case Input.Keys.W:
                moveUp = false;
                break;
            case Input.Keys.A:
                moveLeft = false;
                break;
            case Input.Keys.S:
                moveDown = false;
                break;
            case Input.Keys.D:
                moveRight = false;
                break;
        }

        return true;
    }

    @Override
    public boolean keyTyped(char character) {
        return false;
    }

    @Override
    public boolean touchDown(int screenX, int screenY, int pointer, int button) {
        return false;
    }

    @Override
    public boolean touchUp(int screenX, int screenY, int pointer, int button) {
        return false;
    }

    @Override
    public boolean touchDragged(int screenX, int screenY, int pointer) {
        return false;
    }

    @Override
    public boolean mouseMoved(int screenX, int screenY) {
        return false;
    }

    @Override
    public boolean scrolled(int amount) {
        return false;
    }
}
