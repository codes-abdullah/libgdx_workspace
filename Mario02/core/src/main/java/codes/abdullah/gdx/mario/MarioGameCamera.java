package codes.abdullah.gdx.mario;

import com.badlogic.gdx.graphics.Camera;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.Body;
import com.badlogic.gdx.utils.viewport.Viewport;

import codes.abdullah.gdx.api.GameCamera;
import codes.abdullah.gdx.api.GameCharacter;
import codes.abdullah.gdx.api.GameScreen;

public class MarioGameCamera implements GameCamera {
	private final Viewport viewport;
	private final GameScreen screen;

	public MarioGameCamera(GameScreen screen, Viewport viewport) {
		this.viewport = viewport;
		this.screen = screen;
	}

	@Override
	public void follow(GameCharacter gc) {
		Camera camera = viewport.getCamera();
		Body body = gc.getPhysics().getBody();
		Vector2 pos = body.getPosition();
		if (pos.x > viewport.getWorldWidth() / 2) {
			camera.position.x = pos.x;
		}
	}

	@Override
	public void render(float delta) {
		Camera camera = viewport.getCamera();
		camera.update();
	}

	@Override
	public void resize(int width, int height) {
		this.viewport.update(width, height);
	}

	@Override
	public Camera getCamera() {
		return viewport.getCamera();
	}

	@Override
	public Viewport getViewport() {
		return viewport;
	}

	@Override
	public GameScreen getScreen() {
		return screen;
	}

}
