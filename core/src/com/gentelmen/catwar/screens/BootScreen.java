package com.gentelmen.catwar.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.ScreenAdapter;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.PerspectiveCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g3d.*;
import com.badlogic.gdx.graphics.g3d.attributes.ColorAttribute;
import com.badlogic.gdx.graphics.g3d.environment.DirectionalLight;
import com.badlogic.gdx.graphics.g3d.shaders.DefaultShader;
import com.badlogic.gdx.graphics.g3d.utils.CameraInputController;
import com.badlogic.gdx.graphics.g3d.utils.DefaultTextureBinder;
import com.badlogic.gdx.graphics.g3d.utils.RenderContext;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Vector3;
import com.gentelmen.catwar.CatWarGame;

/**
 * Отображение <s>прикольного</s> логотипа при старте программы
 */
public class BootScreen extends ScreenAdapter {
    // Экземпляр приложения
    private CatWarGame game;

    // Камера
    public PerspectiveCamera camera;

    // Освещение / окружение
    public Environment environment;
    // Отрисовка с шейдером
    public Renderable renderable;
    public RenderContext renderContext;

    // Отрисовка 2D для логотипа
    private SpriteBatch batch;

    // Джентельменская шляпа
    public ModelInstance hat;
    public Shader hatShader;

    // Время для анимаций
    private float timer = 0f;

    private Texture digTexture;
    private Sprite digSprite;

    public BootScreen(CatWarGame game) {
        this.game = game;

        // Создаем окружение (свет)
        environment = new Environment();
        // Общий свет
        environment.set(new ColorAttribute(ColorAttribute.AmbientLight, 0.4f, 0.4f, 0.4f, 1f));
        environment.add(new DirectionalLight().set(0.8f, 0.8f, 0.8f, -1f, -0.8f, -0.2f));

        // Отрисовка 2D для логотипа
        batch = new SpriteBatch();

        // Подгурзка логотипа
        digTexture = new Texture(Gdx.files.internal("images/gentlememens_dig.png"));
        digSprite = new Sprite(digTexture);
        digSprite.setAlpha(0f);

        // Инициализация джентельменской шляпы
        hat = new ModelInstance(game.gameScreen.assetManager.get("models/gentlemen-hat.g3dj", Model.class));

        renderable = new Renderable();
        hat.model.getNode("hat").parts.get(0).setRenderable(renderable);
        renderable.environment = environment;
        renderable.worldTransform.idt();

        renderContext = new RenderContext(new DefaultTextureBinder(DefaultTextureBinder.WEIGHTED, 1));
        String vert = Gdx.files.internal("shaders/hat.vertex.glsl").readString();
        String frag = Gdx.files.internal("shaders/hat.fragment.glsl").readString();
        hatShader = new DefaultShader(renderable, new DefaultShader.Config(vert, frag));
        hatShader.init();

        // Создаем камеру
        camera = new PerspectiveCamera(67, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
        // Указываем позицию камеры
        camera.position.set(3f, 3f, 3f);
        camera.lookAt(0f, 0f, 0f);
        camera.near = 1f;
        camera.far = 300f;
        camera.update();
    }

    @Override
    public void show() {

    }

    @Override
    public void render(float delta) {
        timer += delta;

        if (timer < 1.5f)
        camera.position.set(timer*3, 3f, timer*3);
        camera.lookAt(0f, -1f, 0f);
        camera.update();

        //digSprite.setAlpha(timer < 1.7f ? 0f : MathUtils.clamp(timer - 1.7f, 0f, 1f));

        if (timer > 1.7f && timer < 3f) digSprite.setAlpha(MathUtils.clamp(timer - 1.7f, 0f, 1f));
        if (timer > 6f && timer < 8f) {
            digSprite.setAlpha(MathUtils.clamp(1f - (timer - 6.0f), 0f, 1f));
        }


        // Чистим кадр
        Gdx.gl.glViewport(0, 0, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT | GL20.GL_DEPTH_BUFFER_BIT);

        // Начало отрисовки c шейдером
        renderContext.begin();

        hatShader.begin(camera, renderContext);
        hatShader.render(renderable);
        hatShader.end();

        renderContext.end();
        // Конец отрисовки

        // Начало отрисовки логотипа
        batch.begin();
        digSprite.draw(batch);
        batch.end();
        // Конец отрисовки
    }

    @Override
    public void resize(int width, int height) {
        // Меняем разрешение для камеры
        camera.viewportWidth = width;
        camera.viewportHeight = height;

        float scale = (float) width/1880;

        digSprite.setScale(scale);
        digSprite.setPosition((width / 2f) - (digSprite.getWidth() / 2),  (height / 2f) - (digSprite.getHeight() / 2) - (height / 3f));

        batch.getProjectionMatrix().setToOrtho2D(0, 0, width, height);
    }

    @Override
    public void pause() {

    }

    @Override
    public void resume() {

    }

    @Override
    public void hide() {

    }

    @Override
    public void dispose() {
        hatShader.dispose();
        hat.model.dispose();
    }
}
