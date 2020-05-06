package com.gentelmen.catwar.objects.entity;

import com.badlogic.gdx.Input;
import com.badlogic.gdx.InputProcessor;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.math.Vector3;
import com.gentelmen.catwar.screens.GameScreen;

public class Player extends Triship implements InputProcessor {
    private int score;

    boolean moveUp = false;
    boolean moveLeft = false;
    boolean moveDown = false;
    boolean moveRight = false;
    boolean firePressed = false;

    boolean canMove;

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

    public int getScore() { return score; }

    public void addScore(int value) { score += value; }
}
