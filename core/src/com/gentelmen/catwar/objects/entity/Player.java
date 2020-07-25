package com.gentelmen.catwar.objects.entity;

import com.badlogic.gdx.Application;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.InputProcessor;
import com.badlogic.gdx.controllers.Controller;
import com.badlogic.gdx.controllers.ControllerListener;
import com.badlogic.gdx.controllers.Controllers;
import com.badlogic.gdx.controllers.PovDirection;
import com.badlogic.gdx.math.Vector3;
import com.gentelmen.catwar.CatWarGame;
import com.gentelmen.catwar.GameConfig;
import com.gentelmen.catwar.SoundManager;
import com.gentelmen.catwar.screens.GameScreen;

/*
 * Игровой персонаж. Принимает управление на себя, как клавиатура/мышь, так и геймпады.
 */
public class Player extends Triship implements InputProcessor, ControllerListener {
    // Игровые очки
    private int score;
    private int scoreHealth;

    // Зажатие клавиш
    private boolean moveUp = false;
    private boolean moveLeft = false;
    private boolean moveDown = false;
    private boolean moveRight = false;
    private boolean firePressed = false;

    // Может ли двигаться игрок
    private boolean canMove;
    // Режим бога
    private boolean godMode = false;

    // Время ожидания набора читов
    float cheatSeqTimer = 0f;
    // Последовательности активации читов (бессмысленный набор букв)
    String seqGodMode = "bbcecdjcrhtc";
    String seqBigBoom = "fkkf[fr,fh";
    String seqAnthem = "ktyby;bd";
    // Счетчики набранных символов для активации читов
    int seqGodModeCounter = 0;
    int seqBigBoomCounter = 0;
    int seqAnthemCounter = 0;

    // Конструктор игрока
    public Player(GameScreen gameScreen, Vector3 spawnPosition) {
        super(gameScreen, spawnPosition, GameConfig.playerHealth, GameConfig.playerSpeed, GameConfig.playerColor, false);
        score = 0;
        scoreHealth = 0;
        canMove = true;
    }

    @Override
    public boolean tick(float delta) {
        // Получаем направление камеры
        Vector3 cameraDirection = gameScreen.camera.direction.cpy();
        // Нас не интересует высота
        cameraDirection.y = 0;
        cameraDirection.nor();

        // Обновление таймера набора читов
        if (cheatSeqTimer > 0) cheatSeqTimer -= delta;

        // Движение игрока
        if (canMove) {
            // Вверх
            if (moveUp) {
                controlDirection.add(cameraDirection);
            }
            // Вниз
            if (moveDown) {
                controlDirection.sub(cameraDirection);
            }
            // Вправо
            if (moveRight) {
                if (moveDown) controlDirection.add(cameraDirection.rotate(new Vector3(0, 1, 0), -90));
                else controlDirection.add(cameraDirection.rotate(new Vector3(0, 1, 0), -90));
            }
            // Влево
            if (moveLeft) {
                if (moveDown) controlDirection.add(cameraDirection.rotate(new Vector3(0, 1, 0), 90));
                else controlDirection.add(cameraDirection.rotate(new Vector3(0, 1, 0), 90));
            }

            // Стрельба
            if (firePressed) fire();

            // Работа с геймпадами
            // для устранения косяков, странностей и прочей нечистой нечести перебираем и получаем ввод от всех
            // подключенных геймпадов
            for (Controller gamepad : Controllers.getControllers()) {
                float gamepadZR = 0f, gamepadXR = 0f;
                float gamepadZL = 0f, gamepadXL = 0f;
                // Есть один загадочный прикол (реально загадочный) - для десктопа и веба оси геймпадов инвертированы
                // Без малейшего представления о том, нахрена это было так сделано, так что приходится сюда пихать
                // разную обработку для каждой платформы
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

                // Кнопки стрельбы
                if (gamepad.getButton(0) || gamepad.getButton(2) || gamepad.getButton(4) || gamepad.getButton(5)) fire();
            }
        }

        return super.tick(delta);
    }

    // Выгрузка
    @Override
    public void dispose() {
        //super.dispose();
    }

    // Коллизия объекта (в виде радиуса)
    @Override
    public float getColliderRadius() {
        return 1f;
    }

    // Обработка нажитий клавиш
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
            case Input.Keys.ENTER:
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
            case Input.Keys.P:
            case Input.Keys.ESCAPE:
                gameScreen.gamePause = !gameScreen.gamePause;
                break;
            case Input.Keys.BACKSPACE:
                gameScreen.game.setScreen(CatWarGame.menuScreen);
                break;
            case Input.Keys.NUM_0:
                gameScreen.game.setScreen(CatWarGame.endScreen);
                break;
            case Input.Keys.NUM_1:
                GameConfig.difficulty = 0;
                break;
            case Input.Keys.NUM_2:
                GameConfig.difficulty = 1;
                break;
            case Input.Keys.NUM_3:
                GameConfig.difficulty = 2;
                break;
            case Input.Keys.H:
                useHeal(2);
                break;
        }

        return true;
    }

    // Обработка отжатий клавиш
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

    // Событие нажатие кнопки с символом (не управляющего символа!)
    @Override
    public boolean keyTyped(char character) {
        // Система активации читов
        if (cheatSeqTimer <= 0) {
            // Сброс счетчиков активации по истечении таймера
            seqGodModeCounter = 0;
            seqBigBoomCounter = 0;
        }
        // Режим бога
        if (character == seqGodMode.charAt(seqGodModeCounter)) {
            seqGodModeCounter++;
            if (seqGodModeCounter == seqGodMode.length()) {
                seqGodModeCounter = 0;
                // Режим бога
                godMode = !godMode;
                System.out.println("GOD MODE: " + godMode);
            }
            cheatSeqTimer = 4f;
        }
        // Взрыв всех врагов
        if (character == seqBigBoom.charAt(seqBigBoomCounter)) {
            seqBigBoomCounter++;
            if (seqBigBoomCounter == seqBigBoom.length()) {
                seqBigBoomCounter = 0;
                // TODO: Взрыв всех врагов
                System.out.println("SALAM ALEIKUM!");
            }
            cheatSeqTimer = 4f;
        }
        // Слава пролетариату!
        if (character == seqAnthem.charAt(seqAnthemCounter)) {
            seqAnthemCounter++;
            if (seqAnthemCounter == seqAnthem.length()) {
                seqAnthemCounter = 0;
                CatWarGame.gameScreen.soundManager.PlayAnthem();
                System.out.println("Lenin is alive!");
            }
            cheatSeqTimer = 4f;
        }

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
        gameScreen.game.setScreen(CatWarGame.endScreen);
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

    // При получении урона
    @Override
    public boolean damage(float value) {
        // Урон не наносится в режиме бога
        if (isGod()) return false;
        // Если не бог - караем игрока
        return super.damage(value);
    }

    // Возвращение текущего количества очков
    public int getScore() { return score; }

    // Возвращение текущего количества очков для отхила
    public int getScoreHealth() { return scoreHealth; }

    // Добавление очков
    public void addScore(int value) { score += value; }

    // Добавление очков для отхиливания
    public boolean addScoreHealth(int value) {
        if (scoreHealth == GameConfig.maxScoreHealth) return false;
        scoreHealth += value;
        if (scoreHealth > GameConfig.maxScoreHealth) scoreHealth = GameConfig.maxScoreHealth;
        return true;
    }

    // Отхилка
    public boolean useHeal(int value) {
        if(scoreHealth < 2) return false;
        if(getHealth() == getMaxHealth()){
            return false;
        }
        scoreHealth -= value;

        heal(2);
        return true;
    }

    // Возвращает принадлежность друзьям
    @Override
    public boolean isEnemy() { return false; }

    // Возвращает является ли игрок богом
    public boolean isGod() { return godMode; }

    @Override
    public void fireSound() {
        gameScreen.soundManager.Play(SoundManager.Sounds.SFX_FIRE, 0.025f, 0.5f, 0.8f);
    }
}
