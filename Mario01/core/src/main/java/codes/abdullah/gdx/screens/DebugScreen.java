package codes.abdullah.gdx.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.utils.viewport.Viewport;

public class DebugScreen implements Screen {

    private OrthographicCamera camera;
    private Viewport viewport;

    private SpriteBatch batch;
    private ShapeRenderer shape;

    private Texture texture;

    private float x = 300;
    private float y = 200;

    private BitmapFont font;

    public DebugScreen() {

        camera = new OrthographicCamera();
        viewport = new FitViewport(800, 480, camera);

        batch = new SpriteBatch();
        shape = new ShapeRenderer();

        texture = new Texture("libgdx150.png");
        font = new BitmapFont();
    }

    @Override
    public void render(float delta) {

        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        camera.update();
        batch.setProjectionMatrix(camera.combined);
        shape.setProjectionMatrix(camera.combined);

        // draw sprite
        batch.begin();
        batch.draw(texture, x, y);
        font.draw(batch, "WORLD: " + x + ", " + y, x, y + 40);
        batch.end();

        // draw marker
        shape.begin(ShapeRenderer.ShapeType.Filled);
        shape.circle(x, y, 4);
        shape.end();

        debugMouse();
    }

    private void debugMouse() {

        Vector3 mouseWorld = camera.unproject(
                new Vector3(Gdx.input.getX(), Gdx.input.getY(), 0));

        System.out.println(
                "Screen: " + Gdx.input.getX() + "," + Gdx.input.getY()
                + " | World: " + mouseWorld.x + "," + mouseWorld.y);
    }

    @Override
    public void resize(int width, int height) {
        viewport.update(width, height);
    }

    @Override public void show() {}
    @Override public void hide() {}
    @Override public void pause() {}
    @Override public void resume() {}

    @Override
    public void dispose() {
        texture.dispose();
        batch.dispose();
        shape.dispose();
        font.dispose();
    }
}