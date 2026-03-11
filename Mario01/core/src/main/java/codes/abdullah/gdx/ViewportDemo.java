package codes.abdullah.gdx;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.utils.viewport.Viewport;

public class ViewportDemo extends ApplicationAdapter {
	SpriteBatch batch;
	Sprite sprite;
	OrthographicCamera camera;
	Viewport viewport;

	@Override
	public void create() {
		batch = new SpriteBatch();
		sprite = new Sprite(new Texture(Gdx.files.internal("xxx.png")));
//		sprite.setPosition(0, 0);
//		sprite.setSize(1924, 1084);

		camera = new OrthographicCamera();
		viewport = new FitViewport(500, 500, camera);
		viewport.apply();

		float xdiff = sprite.getWidth() - viewport.getWorldWidth();
		float ydiff = sprite.getHeight() - viewport.getWorldHeight();
		System.out.println(xdiff+"x"+ydiff);
		camera.position.set((camera.viewportWidth + xdiff) / 2, (camera.viewportHeight + ydiff) / 2, 0);
	}

	@Override
	public void render() {
		if (Gdx.input.isKeyPressed(Input.Keys.RIGHT)) {
			System.out.println(camera.position);
			camera.position.x = camera.position.x + 1;
		}  if (Gdx.input.isKeyPressed(Input.Keys.LEFT)) {
			System.out.println(camera.position);
			camera.position.x = camera.position.x - 1;
		}  if (Gdx.input.isKeyPressed(Input.Keys.UP)) {
			System.out.println(camera.position);
			camera.position.y = camera.position.y + 1;
		}  if (Gdx.input.isKeyPressed(Input.Keys.DOWN)) {
			System.out.println(camera.position);
			camera.position.y = camera.position.y - 1;
		}

		camera.update();
		Gdx.gl.glClearColor(0, 0, 0, 1);
		Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

		batch.setProjectionMatrix(camera.combined);
		batch.begin();
		sprite.draw(batch);
		batch.end();
	}

	@Override
	public void dispose() {
		sprite.getTexture().dispose();
	}

	@Override
	public void resize(int width, int height) {
		float xdiff = sprite.getWidth() - viewport.getWorldWidth();
		float ydiff = sprite.getHeight() - viewport.getWorldHeight();
		viewport.update(width, height);
		camera.position.set((camera.viewportWidth + xdiff) / 2, (camera.viewportHeight + ydiff) / 2, 0);
	}
}