package com.gentelmen.catwar;

import com.badlogic.gdx.graphics.Color;

public class GameConfig {
    /***   ВЕРСИЯ ИГРЫ                    ***/
    public static final String gameVersion = "pre 0.10.0";
    public static final String gameGitInfo = "{CI_INFO}";

    /***   Основные настройки игры        ***/
    // Режим online
    public static final boolean onlineMode = false;
    // Сайт с online сервисом
    public static final String onlineServiceURL = "http://catwar.t.frogling.com";
    // Размер окна при старте
    public static final int screenWidth = 990;
    public static final int screenHeight = 640;
    // Размеры карты
    public static final int mapSize = 50;
    // Предел реагирования джойстиков для геймпадов
    public static final float gamepadDeadzone = 0.2f;
    // Показ логотипа джентельмемов
    public static final boolean showBootlogo = true;
    // Отображение города
    public static final boolean showCityMap = true;

    /***   Настройки вида                 ***/
    // Цвет игрока
    public static final Color playerColor = new Color(0.29f, 0.25f, 0.92f, 1f);
    // Цвет врагов и бомб
    public static final Color enemyColor = new Color(0.92f,0.25f,0.29f,1f);
    // Цвет бонусов исцеления
    public static final Color healColor = new Color( 0.29f, 0.25f, 0.92f, 1f);
    // Цвет бомб
    public static final Color bombColor = new Color(0.1f,0.1f,0.1f,1f);

    /***   Настройки геймплея             ***/
    // Высота полета всех воздушных существ
    public static final float gameHeight = 8f;
    // Количество жизней игрока
    public static final float playerHealth = 10f;
    // Скорость игрока
    public static final float playerSpeed = 15f;
    // Количество жизней врага
    public static final float enemyTrishipHealth = 2f;
    // Скорость врага
    public static final float enemyTrishipSpeed = 10f;
    // Скорость пули
    public static final float bulletSpeed = 0.5f;
    // Время жизни пули
    public static final float bulletLifetime = 5f;
    // Стандартная скорость стрельбы кораблей
    public static final float bulletFireCooldown = 0.3f;
    // Стандартная скорость жизни бонуса
    public static final float bonusLifeTime = 20f;
    // Коэфициент замедления кораблей (трение в пространстве)
    public static final float shipFriction = 0.99f;
    // Уровень сложности игры | 0 easy | 1 normal | 2 hard
    public static int difficulty = 1;
    // Максимальное количество для отхила
    public static int maxScoreHealth = 10;
}
