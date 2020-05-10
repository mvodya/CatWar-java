package com.gentelmen.catwar.objects.entity;

import com.badlogic.gdx.Application;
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
import com.gentelmen.catwar.GameConfig;
import com.gentelmen.catwar.objects.GameObject;
import com.gentelmen.catwar.screens.GameScreen;

public class Player extends Triship implements InputProcessor, ControllerListener {
    private int score;

    private int selectedController = 1;

    boolean moveUp = false;
    boolean moveLeft = false;
    boolean moveDown = false;
    boolean moveRight = false;
    boolean firePressed = false;

    boolean canMove;

    public Player(GameScreen gameScreen, Vector3 spawnPosition) {
        super(gameScreen, spawnPosition, GameConfig.playerHealth, GameConfig.playerSpeed, GameConfig.playerColor, false);
        score = 0;
        canMove = true;
    }

    @Override
    public boolean tick(float delta) {
        Vector3 cameraDirection = gameScreen.camera.direction.cpy();
        cameraDirection.y = 0;
        cameraDirection.nor();

        if (canMove) {
            if (moveUp) {
                controlDirection.add(cameraDirection);
            }
            if (moveDown) {
                controlDirection.sub(cameraDirection);
            }
            if (moveRight) {
                if (moveDown) controlDirection.add(cameraDirection.rotate(new Vector3(0, 1, 0), -90));
                else controlDirection.add(cameraDirection.rotate(new Vector3(0, 1, 0), -90));
            }
            if (moveLeft) {
                if (moveDown) controlDirection.add(cameraDirection.rotate(new Vector3(0, 1, 0), 90));
                else controlDirection.add(cameraDirection.rotate(new Vector3(0, 1, 0), 90));
            }

            if (firePressed) fire();

            boolean gamepadCorrection = false;
            for (Controller gamepad : Controllers.getControllers()) {
                float gamepadZR = 0f, gamepadXR = 0f;
                float gamepadZL = 0f, gamepadXL = 0f;
                if (Gdx.app.getType() == Application.ApplicationType.Desktop) {
                    gamepadZR += gamepad.getAxis(0);
                    gamepadXR += gamepad.getAxis(1);
                    gamepadZL += gamepad.getAxis(2);
                    gamepadXL += gamepad.getAxis(3);
                } else {
                    gamepadZR += gamepad.getAxis(1);
                    gamepadXR += gamepad.getAxis(0);
                    gamepadZL += gamepad.getAxis(3);
                    gamepadXL += gamepad.getAxis(2);
                }

                if (Math.abs(gamepadZR) > GameConfig.gamepadDeadzone) {
                    controlDirection.add(cameraDirection.cpy().scl(-1*gamepadZR));
                }
                if (Math.abs(gamepadXR) > GameConfig.gamepadDeadzone) {
                    controlDirection.add(cameraDirection.cpy().rotate(new Vector3(0, 1, 0), -90).scl(gamepadXR));
                }
                if (Math.abs(gamepadZL) > GameConfig.gamepadDeadzone) {
                    controlDirection.add(cameraDirection.cpy().scl(-1*gamepadZL));
                }
                if (Math.abs(gamepadXL) > GameConfig.gamepadDeadzone) {
                    controlDirection.add(cameraDirection.cpy().rotate(new Vector3(0, 1, 0), -90).scl(gamepadXL));
                }

                if (gamepad.getButton(0) || gamepad.getButton(2) || gamepad.getButton(4) || gamepad.getButton(5)) fire();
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
    public float getColliderRadius() {
        return 1f;
    }

    @Override
    public void collision(GameObject other) {
        super.collision(other);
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
            case Input.Keys.APOSTROPHE:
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
            case Input.Keys.F11:
                if (!Gdx.graphics.isFullscreen())
                    Gdx.graphics.setFullscreenMode(Gdx.graphics.getDisplayMode());
                else
                    Gdx.graphics.setWindowedMode(GameConfig.screenWidth, GameConfig.screenHeight);
                break;
            case Input.Keys.CONTROL_RIGHT:
                heal(6f);
                canMove = true;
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
        return false;
    }

    @Override
    public boolean buttonUp(Controller controller, int buttonCode) {
        return false;
    }

    @Override
    public boolean axisMoved(Controller controller, int axisCode, float value) {
        return false;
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

    @Override
    public boolean isEnemy() { return false; }
}
