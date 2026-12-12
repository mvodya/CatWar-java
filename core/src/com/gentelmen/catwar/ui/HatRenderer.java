package com.gentelmen.catwar.ui;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Camera;
import com.badlogic.gdx.graphics.g3d.Model;
import com.badlogic.gdx.graphics.g3d.Renderable;
import com.badlogic.gdx.graphics.g3d.Shader;
import com.badlogic.gdx.graphics.g3d.shaders.DefaultShader;
import com.badlogic.gdx.graphics.g3d.utils.DefaultTextureBinder;
import com.badlogic.gdx.graphics.g3d.utils.RenderContext;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.utils.Disposable;

/**
 * Отрисовка джентельмемской шляпы на заставке и в титрах
 */
public class HatRenderer implements Disposable {
    // Джентельмемская шляпа
    private final Renderable hat = new Renderable();
    // Отрисовка с шейдером
    private final RenderContext context = new RenderContext(new DefaultTextureBinder(DefaultTextureBinder.LRU, 1));
    // Освещение / окружение
    private final Shader shader;

    public HatRenderer(Model model) {
        // Инициализация джентельмемской шляпы
        model.getNode("hat").parts.first().setRenderable(hat);
        // Общий свет
        String vertex = Gdx.files.internal("shaders/hat.vertex.glsl").readString();
        // Цвет шляпы
        String fragment = Gdx.files.internal("shaders/hat.fragment.glsl").readString();
        // Создаем окружение (свет)
        shader = new DefaultShader(hat, new DefaultShader.Config(vertex, fragment));
        shader.init();
    }

    public void draw(Camera camera, float angle, float tilt) {
        // Поворот и наклон шляпы
        hat.worldTransform.setToRotation(Vector3.Y, angle).rotate(Vector3.Z, tilt);
        // Начало отрисовки c шейдером
        context.begin();
        shader.begin(camera, context);
        // Отрисовка шляпы
        shader.render(hat);
        shader.end();
        context.end();
        // Конец отрисовки
    }

    @Override
    public void dispose() {
        // Освобождаем только шейдер, моделью управляет AssetManager
        shader.dispose();
    }
}
