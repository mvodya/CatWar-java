package com.gentelmen.catwar.objects.entity;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.InputProcessor;
import com.badlogic.gdx.controllers.Controller;
import com.badlogic.gdx.controllers.ControllerListener;
import com.badlogic.gdx.controllers.Controllers;
import com.badlogic.gdx.controllers.PovDirection;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Vector3;
import com.gentelmen.catwar.screens.GameScreen;

public class Player extends Triship implements InputProcessor, ControllerListener {
    private int score;

    boolean moveUp = false;
    boolean moveLeft = false;
    boolean moveDown = false;
    boolean moveRight = false;
    boolean firePressed = false;

    boolean canMove;

    float gamepadAxisZ = 0f;
    float gamepadAxisX = 0f;

    public Player(GameScreen gameScreen) {
        super(gameScreen, 6, 15, new Color(0.29f, 0.25f, 0.92f, 1), false);
        score = 0;
        canMove = true;
    }

    @Override
    public boolean tick(float delta) {
        if (canMove) {
            if (moveUp) {
                controlDirection.x += -1;
                controlDirection.z += -1;
            }
            if (moveDown) {
                controlDirection.x += 1;
                controlDirection.z += 1;
            }
            if (moveRight) {
                controlDirection.x += 1;
                controlDirection.z += -1;
            }
            if (moveLeft) {
                controlDirection.x += -1;
                controlDirection.z += 1;
            }

            if (firePressed) fire();

            if (Math.abs(gamepadAxisZ) > 0.2 || Math.abs(gamepadAxisX) > 0.2) {
                controlDirection.z = gamepadAxisZ;
                controlDirection.x = gamepadAxisX;
                controlDirection.rotate(new Vector3(0, 1, 0), 45);
            }
        }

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
            case Input.Keys.SPACE:
                firePressed = true;
                break;
            case Input.Keys.F6:
                damage(1f);
                break;
            case Input.Keys.F7:
                heal(1f);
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
            case Input.Keys.SPACE:
                firePressed = false;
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

    @Override
    protected void death() {
        canMove = false;
    }

    @Override
    public void connected(Controller controller) {
    }

    @Override
    public void disconnected(Controller controller) {
    }

    @Override
    public boolean buttonDown(Controller controller, int buttonCode) {
        switch (buttonCode) {
            case 2:
                firePressed = true;
                break;
        }
        return true;
    }

    @Override
    public boolean buttonUp(Controller controller, int buttonCode) {
        switch (buttonCode) {
            case 2:
                firePressed = false;
                break;
        }
        return true;
    }

    @Override
    public boolean axisMoved(Controller controller, int axisCode, float value) {
        switch (axisCode) {
            case 0:
                gamepadAxisZ = value;
                break;
            case 1:
                gamepadAxisX = value;
                break;
        }
        return true;
    }

    @Override
    public boolean povMoved(Controller controller, int povCode, PovDirection value) {
        return false;
    }

    @Override
    public boolean xSliderMoved(Controller controller, int sliderCode, boolean value) {
        return false;
    }

    @Override
    public boolean ySliderMoved(Controller controller, int sliderCode, boolean value) {
        return false;
    }

    @Override
    public boolean accelerometerMoved(Controller controller, int accelerometerCode, Vector3 value) {
        return false;
    }

    public int getScore() { return score; }

    public void addScore(int value) { score += value; }
}
