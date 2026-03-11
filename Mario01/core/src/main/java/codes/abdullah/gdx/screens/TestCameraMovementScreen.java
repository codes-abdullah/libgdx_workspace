package codes.abdullah.gdx.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.Camera;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.physics.box2d.Body;
import com.badlogic.gdx.physics.box2d.Box2DDebugRenderer;
import com.badlogic.gdx.physics.box2d.World;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.utils.viewport.Viewport;

import codes.abdullah.gdx.MainGDX;

public class TestCameraMovementScreen implements Screen {
	World world;
	Box2DDebugRenderer b2dr;
	Viewport vp;
	OrthographicCamera cam;
	Texture img;
	MainGDX main;
	Body c;
	TextureAtlas a;
	

	public TestCameraMovementScreen(MainGDX m) {
		main=m;
        img = new Texture("libgdx150.png");
        a = new TextureAtlas("mario/character/mario_and_enemies/all.pack");
        // This creates a camera that views 500 units wide, and as many vertically as the aspect ratio of the window allows
        float aspectRatio = Gdx.graphics.getWidth() / (float)Gdx.graphics.getHeight();
        float worldWidth = 500;
        float worldHeight = worldWidth / aspectRatio;
        cam = new OrthographicCamera(worldWidth, worldHeight);
        cam.position.set(worldWidth / 2, worldHeight / 2, 1.0f); // Center the camera on the world so that lower-left of the screen is at (0, 0)
	}

	@Override
	public void show() {
		// TODO Auto-generated method stub

	}

	@Override
	public void render(float delta) {
		Gdx.gl.glClearColor(0.15f, 0.15f, 0.2f, 1f);
		Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

		if (Gdx.input.isKeyPressed(Input.Keys.RIGHT)) {
			cam.position.x += 100 * delta;
		} else if (Gdx.input.isKeyPressed(Input.Keys.LEFT)) {
			cam.position.x -= 100 * delta;
		}

		if (Gdx.input.isKeyPressed(Input.Keys.UP)) {
			cam.position.y += 100 * delta;
		} else if (Gdx.input.isKeyPressed(Input.Keys.DOWN)) {
			cam.position.y -= 100 * delta;
		}

		
		
        cam.update();
        main.batch.setProjectionMatrix(cam.combined);
        main.batch.begin();
        // Draw the image at the top-right corner by subtracting the width of the image from width of the camera viewport (and vice versa for the height).
        main.batch.draw(img, cam.viewportWidth - img.getWidth(), cam.viewportHeight - img.getHeight());
        main.batch.end();		
		System.out.println(cam.position);
		
	}

	@Override
	public void resize(int width, int height) {
//		vp.update(width, height);
	}

	@Override
	public void pause() {
		// TODO Auto-generated method stub

	}

	@Override
	public void resume() {
		// TODO Auto-generated method stub

	}

	@Override
	public void hide() {
		// TODO Auto-generated method stub

	}

	@Override
	public void dispose() {
//		img.dispose();
	}

}
