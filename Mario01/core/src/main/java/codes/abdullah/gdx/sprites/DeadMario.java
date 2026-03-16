package codes.abdullah.gdx.sprites;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Batch;

import codes.abdullah.gdx.MainGDX;
import codes.abdullah.gdx.Utils;
import static codes.abdullah.gdx.Utils.ppm;
public class DeadMario {
	float x;
	float y;

	private float velocityY;
	private float gravity = ppm(-180f); // pixels per second^2

	boolean active, started;
	Mario m;

	public DeadMario(Mario m) {
		this.m = m;
	}

	public void startDeath() {
		if (started)
			return;
		this.x = m.getBodyBox().getBody().getPosition().x;
		this.y = m.getBodyBox().getBody().getPosition().y 
				;

		started=true;
		active = true;
		velocityY = ppm(100f); // initial jump upward
	}

	public void update(float delta) {
		if (!active)
			return;

		velocityY += Utils.velocity((gravity * delta));
		y += velocityY * delta;
	}

	public void draw(Batch batch) {
		if (!active)
			return;
		batch.draw(m, x, y, ppm(16), ppm(16));
	}

	public boolean isOffScreen() {
		return y + m.getHeight() < 0;
	}
}