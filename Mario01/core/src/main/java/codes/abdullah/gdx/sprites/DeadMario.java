package codes.abdullah.gdx.sprites;

import static codes.abdullah.gdx.Utils.ppm;

import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.math.Vector2;

import codes.abdullah.gdx.Utils;

public class DeadMario {
	private static final float VELOCITY = Utils.velocity(5f);
	private float x, y;

	private float jumpHeight;
	private float gravity = ppm(-90f);

	private boolean active;
	private Mario m;

	public DeadMario(Mario m) {
		this.m = m;
	}

	public void activateDeath() {
		if (active)
			return;
		Vector2 pos = m.getBodyBox().getBody().getPosition();
		this.x = pos.x;
		this.y = pos.y;
		active = true;
		jumpHeight = ppm(200f); // initial jump upward
	}

	public void update(float delta) {
		if (!active)
			return;

		jumpHeight += (gravity * delta) * VELOCITY;
		y += jumpHeight * delta;
	}
	
	public boolean isActive() {
		return active;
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