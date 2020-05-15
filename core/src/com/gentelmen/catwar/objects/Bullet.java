package com.gentelmen.catwar.objects;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.VertexAttributes;
import com.badlogic.gdx.graphics.g3d.Material;
import com.badlogic.gdx.graphics.g3d.ModelInstance;
import com.badlogic.gdx.graphics.g3d.attributes.ColorAttribute;
import com.badlogic.gdx.graphics.g3d.utils.ModelBuilder;
import com.badlogic.gdx.math.Quaternion;
import com.badlogic.gdx.math.Vector3;
import com.gentelmen.catwar.GameConfig;
import com.gentelmen.catwar.objects.entity.Entity;
import com.gentelmen.catwar.objects.entity.MegacatHead;
import com.gentelmen.catwar.objects.entity.Player;
import com.gentelmen.catwar.objects.fx.BulletFX;
import com.gentelmen.catwar.screens.GameScreen;

/*
 * Пуля. Просто пуля. Летит в перед до тех пор, пока не столкнотся с существом. Пуля умная и наности урон только
 * враждебным ей целям. Имеет цвет, задаваемый стрелком.
 */
public class Bullet extends GameObject {
    // Принадлежность к врагам
    // если true - значит атакуем игроков
    boolean enemyFire;
    // Цвет
    Color color;
    // Направление
    Vector3 direction;

    // Конструктор пули
    public Bullet(GameScreen gameScreen, Vector3 position, Quaternion rotation, Color color, boolean isEnemy) {
        super(gameScreen);
        // Сразу задаем положение и поворот
        instance.transform.setToTranslation(position);
        instance.transform.rotate(rotation);
        // Указываем цвет
        instance.materials.get(0).set(ColorAttribute.createDiffuse(color));
        this.color = color;
        enemyFire = isEnemy;
        // Вычисляем направление
        direction = new Vector3(0, 0, GameConfig.bulletSpeed);
        direction.mul(getRotation());
    }

    // Счетчик времени жизни пули
    float lifetime = 0f;

    // Игровая логика
    @Override
    public boolean tick(float delta) {
        Vector3 position = getPosition();
        Quaternion rotation = getRotation();

        // Проверка границ карты
        if (position.x < 0 || position.z < 0 || position.x > 245 || position.z > 245)  {
            float playerDistance = gameScreen.player.getPosition().sub(position).len();
            if (playerDistance < 50f) spawnDerbits();
            kill();
        }

        // Движение
        position.add(direction);
        instance.transform.setTranslation(position);

        // Контроль времени жизни пули
        lifetime += delta;
        if (lifetime > GameConfig.bulletLifetime) kill();
        return super.tick(delta);
    }

    // Выгрузка
    @Override
    public void dispose() {
        super.dispose();
    }

    // Создание инстанса
    @Override
    public void setup() {
        ModelBuilder modelBuilder = new ModelBuilder();
        // Создаем простенькую удлиненную коробку
        model = modelBuilder.createBox(0.3f, 0.3f, 1f,
                new Material(ColorAttribute.createDiffuse(new Color(0.89f, 0.85f, 0.52f, 1))),
                VertexAttributes.Usage.Position | VertexAttributes.Usage.Normal);
        instance = new ModelInstance(model);
    }

    // Коллизия объекта (в виде радиуса)
    @Override
    public float getColliderRadius() {
        return 1f;
    }

    // Событие коллизии
    @Override
    public void collision(GameObject other) {
        // Если объект столкновения существо
        if (other instanceof Entity) {
            if (((Entity) other).isEnemy() && !enemyFire) {
                // Для вражесткого существа
                ((Entity) other).damage(1f);
                spawnDerbits();
                kill();
            } else if (other instanceof Player && enemyFire) {
                // Для дружетвенного существа
                ((Player) other).damage(1f);
                spawnDerbits();
                kill();
            } else if (other instanceof MegacatHead && !enemyFire) {
                // Для мегакота (точнее его головы, да, она отдельно от кота, и нет, его не зовут Джек)
                ((Entity) other).damage(1f);
                spawnDerbits();
                kill();
            }
        }
        // Если объект столкновения пуля
        if (other instanceof Bullet) {
            spawnDerbits();
            // Четь пули запятнана, она столкнулась с себе подобным. Нужно смыть позор! (по-японски, разумеется)
            harakiri();
        }
        super.collision(other);
    }

    // Создание эффекта осколков
    void spawnDerbits() {
        BulletFX bulletFX = new BulletFX(gameScreen, getPosition(), getRotation(), color.cpy());
        gameScreen.gameFXs.add(bulletFX);
    }
}
