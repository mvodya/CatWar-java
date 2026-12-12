package com.gentelmen.catwar.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.ScreenAdapter;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.PerspectiveCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.HdpiUtils;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.viewport.ExtendViewport;
import com.gentelmen.catwar.CatWarGame;
import com.gentelmen.catwar.ui.HatRenderer;

/**
 * Отображение окна настроек игры
 */
public class AboutScreen extends ScreenAdapter {
    // Авторы игры
    private static final String AUTHORS = "Mark Vodyanitskiy\nArkadiy Shneider\nDanil Maltsev\nElena Bova";
    // Цвет подписей
    private static final Color CAPTION = new Color(0.68f, 0.71f, 0.8f, 1f);

    // Экземпляр приложения
    private final CatWarGame game;
    // Джентельмемская шляпа
    private final HatRenderer hatRenderer;
    // Камера для отрисовки шляпы
    private final PerspectiveCamera hatCamera = new PerspectiveCamera(67f, 1.5f, 1f);
    // Отрисовка 2D для титров
    private final ExtendViewport viewport = new ExtendViewport(960, 600);
    private final SpriteBatch batch = new SpriteBatch();
    // Шрифт
    private final BitmapFont font = new BitmapFont(Gdx.files.internal("fonts/chava.fnt"));
    // Спрайт кнопки Back
    private final Sprite back = new Sprite(new Texture("images/back.png"));
    // Вектор для хранения координат щелчка мыши
    private final Vector2 touch = new Vector2();

    // Угол поворота шляпы
    private float angle;
    // Положение текста
    private float textX, textY;
    // Положение и размеры области отрисовки шляпы
    private int hatX, hatY, hatWidth, hatHeight;

    public AboutScreen(CatWarGame game, HatRenderer hatRenderer) {
        this.game = game;
        this.hatRenderer = hatRenderer;
        // Указываем позицию камеры
        hatCamera.position.set(0, 1.95f, 3.9f);
        hatCamera.lookAt(0, -0.32f, 0);
        hatCamera.update();
        // Настройка шрифта
        font.setUseIntegerPositions(false);
        // Размер и положение кнопки Back
        back.setSize(100, 100 * back.getHeight() / back.getWidth());
        back.setPosition(24, 24);
    }

    @Override
    public void resize(int width, int height) {
        if (width <= 0 || height <= 0) return;
        // В узком окне располагаем шляпу над текстом
        boolean stacked = width < height;
        // Меняем размеры области отрисовки титров
        viewport.setMinWorldWidth(stacked ? 540 : 960);
        viewport.setMinWorldHeight(stacked ? 960 : 600);
        viewport.update(width, height, true);
        batch.setProjectionMatrix(viewport.getCamera().combined);

        // Находим центр окна
        float centerX = viewport.getWorldWidth() / 2f;
        float centerY = viewport.getWorldHeight() / 2f;
        // Расположение текста
        textX = centerX - (stacked ? 210 : 406);
        textY = centerY + (stacked ? -4 : 174);

        // Рассчитываем коэффициент масштабирования шляпы
        float scale = width / viewport.getWorldWidth();
        // Размеры области отрисовки шляпы
        hatHeight = Math.round((stacked ? 470 : 555) * scale);
        hatWidth = Math.round(hatHeight * hatCamera.viewportWidth);
        // Расположение шляпы
        hatX = Math.round((centerX + (stacked ? 0 : 218)) * scale) - hatWidth / 2;
        hatY = Math.round((centerY + (stacked ? 224 : 8)) * scale) - hatHeight / 2;
    }

    @Override
    public void render(float delta) {
        // Чистим кадр
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT | GL20.GL_DEPTH_BUFFER_BIT);
        batch.begin();
        // Затемняем фон главного меню
        batch.setColor(1, 1, 1, 0.5f);
        CatWarGame.menuScreen.drawBackground(batch, (int) viewport.getWorldWidth(), (int) viewport.getWorldHeight());
        batch.setColor(Color.WHITE);
        // Название команды
        drawText("GENTLEMEMES.", 0, 3f, Color.WHITE);
        // Список авторов
        drawText("Developed by", 94, 1.5f, CAPTION);
        drawText(AUTHORS, 139, 2f, Color.WHITE);
        drawText("in 2020 (updates & fixes in 2026)", 330, 1.25f, CAPTION);
        // Кнопка Back
        back.draw(batch);
        batch.end();

        // Отрисовка вращающейся шляпы
        HdpiUtils.glViewport(hatX, hatY, hatWidth, hatHeight);
        angle = (angle + delta * 36f) % 360f;
        hatRenderer.draw(hatCamera, angle, 10f);
        // Возвращаем область отрисовки на все окно
        viewport.apply();

        if (Gdx.input.isKeyJustPressed(Input.Keys.ESCAPE) || backPressed()) {
            // Действие кнопки Back
            game.setScreen(CatWarGame.menuScreen);
        }
    }

    private boolean backPressed() {
        if (!Gdx.input.justTouched()) return false;
        // Переводим координаты мыши в координаты окна титров
        viewport.unproject(touch.set(Gdx.input.getX(), Gdx.input.getY()));
        return back.getBoundingRectangle().contains(touch);
    }

    private void drawText(String text, float offset, float scale, Color color) {
        // Размер и цвет текста
        font.getData().setScale(scale);
        font.setColor(color);
        font.draw(batch, text, textX, textY - offset);
    }

    @Override
    public void dispose() {
        back.getTexture().dispose();
        font.dispose();
        batch.dispose();
    }
}
