package codes.abdullah.gdx.sprites;

import static codes.abdullah.gdx.Utils.ppm;

import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.Body;
import com.badlogic.gdx.physics.box2d.Filter;

import codes.abdullah.gdx.MainGDX;
import codes.abdullah.gdx.UIInteractiveCharacterStateMarker.StateEnum;
import codes.abdullah.gdx.screens.PlayScreen;

public abstract class Enemy extends AbstractCharacter {
	/** holder to avoid calling reverse on next frame */
	private boolean justReversed = false;

	private float linearVelocity;
	private float hideSpriteTimer = 2;
	private final Vector2 lastPos = new Vector2();
	private float jamTimer = 0f;
	public static final BodyBits ENEMY_AND_OBJECTS = BodyBits.of(BodyBit.ENEMY).or(BodyBit.values()).not(BodyBit.MARIO,
			BodyBit.DESTROYED, BodyBit.GROUND);
	public static final BodyBits ENEMY_AND_MARIO = BodyBits.of(BodyBit.ENEMY, BodyBit.MARIO);

	public Enemy(PlayScreen ps, String textureName, Vector2 initialPosition) {
		super(ps, textureName, initialPosition);
		linearVelocity = getVelocity();
	}

	@Override
	public void render(float delta) {
		super.render(delta);
		if (isDestroyed()) {
			hideSpriteTimer -= delta;
			return;
		}

		getState().setX(StateEnum.RUN);

		Body body = getBodyBox().getBody();

		// trying to move
		body.setLinearVelocity(ppm(linearVelocity), body.getLinearVelocity().y);

		Vector2 currentPos = body.getPosition();
		float movedX = Math.abs(currentPos.x - lastPos.x);

		boolean tryingToMove = Math.abs(linearVelocity) > 0.01f;
		boolean barelyMoved = movedX < 0.001f;

		if (tryingToMove && barelyMoved) {
			jamTimer += delta;
			if (jamTimer > 0.2f) {
				// =================
				// here, the body considered jammed, must be reversed
				// =================
				if (!justReversed)
					reverseRun();
				else
					justReversed = false;
			}
		} else {
			jamTimer = 0f;
		}

		lastPos.set(currentPos);
	}

	@Override
	public void destroy() {
		if (isDestroyed())
			return;

		Filter f = new Filter();
		f.categoryBits = BodyBit.DESTROYED.bit();
		getState().setX(StateEnum.STAND);
		getBodyBox().getBodyFixture().setFilterData(f);
		getPlayScreen().queueToDestroy(getBodyBox().getBody());
	}

	@Override
	public void draw(Batch batch) {
		if (hideSpriteTimer > 0)
			super.draw(batch);
	}

	@Override
	public BodyBits getBodyMaskBits() {
		return super.getBodyMaskBits().or(BodyBit.ENEMY);
	}

	public void reverseRun() {
		justReversed = true;
		linearVelocity = -linearVelocity;
	}
}
