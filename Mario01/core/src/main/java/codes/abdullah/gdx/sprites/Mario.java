package codes.abdullah.gdx.sprites;

import static codes.abdullah.gdx.Utils.ppm;
import static codes.abdullah.gdx.Utils.velocity;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.physics.box2d.Body;
import com.badlogic.gdx.physics.box2d.Filter;

import codes.abdullah.gdx.UIInteractiveCharacterAtlasCoordinates;
import codes.abdullah.gdx.UIInteractiveCharacterBodyBox;
import codes.abdullah.gdx.UIInteractiveCharacterStateMarker;
import codes.abdullah.gdx.UIInteractiveCharacterStateMarker.StateEnum;
import codes.abdullah.gdx.UIInteractiveObject;
import codes.abdullah.gdx.Utils;
import codes.abdullah.gdx.screens.PlayScreen;

public class Mario extends AbstractCharacter {

	private float xImpulseFactor, xImpulse, xVelocityLimit;
	private static final Vector2 WORLD_INITIAL_POSITION = new Vector2(30, 300);
	private static final UIInteractiveCharacterAtlasCoordinates LITTLE_MARIO_RUN = new UIInteractiveCharacterAtlasCoordinates(
			Utils.ATLAS_LITTLE_MARIO, 1, 16, 16, 3);
	private static final UIInteractiveCharacterAtlasCoordinates LITTLE_MARIO_JUMP = new UIInteractiveCharacterAtlasCoordinates(
			Utils.ATLAS_LITTLE_MARIO, 5, 16, 16, 1);
	private static final UIInteractiveCharacterAtlasCoordinates LITTLE_MARIO_STAND = new UIInteractiveCharacterAtlasCoordinates(
			Utils.ATLAS_LITTLE_MARIO, 0, 16, 16, 1);
	private static final UIInteractiveCharacterAtlasCoordinates LITTLE_MARIO_BREAKING = new UIInteractiveCharacterAtlasCoordinates(
			Utils.ATLAS_LITTLE_MARIO, 4, 16, 16, 1);
	private static final UIInteractiveCharacterAtlasCoordinates LITTLE_MARIO_DESTROYED = new UIInteractiveCharacterAtlasCoordinates(
			Utils.ATLAS_LITTLE_MARIO, 6, 16, 16, 1);
	private static final int MARIO_LINEAR_VELOCITY = velocity(10);
	public Mario(PlayScreen ps) {
		this(ps, Utils.ATLAS_LITTLE_MARIO);
	}

	public Mario(PlayScreen ps, String textureName) {
		super(ps, textureName, WORLD_INITIAL_POSITION);
		Body body = getBodyBox().getBody();
		// ================
//		PolygonShape footShape = new PolygonShape();
//		Vector2[] vertices = new Vector2[4];
//		vertices[0] = ppm(new Vector2(-3, 10));
//		vertices[1] = ppm(new Vector2(3, 10));
//		vertices[2] = ppm(new Vector2(-3, 8));
//		vertices[3] = ppm(new Vector2(3, 8));
//		footShape.set(vertices);
//		
//		FixtureDef headFixtureDef = new FixtureDef();
//		headFixtureDef.shape = footShape;
//		headFixtureDef.restitution = 0.5f;
//		headFixtureDef.filter.categoryBits = getBodyCategoryBits().bits();
//		headFixtureDef.filter.maskBits = getBodyMaskBits().bits();
////		headFixtureDef.friction = 0f;
//
//		body.createFixture(headFixtureDef).setUserData(this);
	}

	@Override
	public BodyBits getBodyCategoryBits() {
		return BodyBits.of(BodyBit.MARIO);
	}

	DeadMario deadMario = new DeadMario(this);

	@Override
	public void draw(Batch batch) {
		Vector2 b = getBodyBox().getBody().getPosition();
		String str = String.format("mario: %.2fx%.2f", b.x, b.y);
		getPlayScreen().getDebugHud().updateOtherLabel(str);
		if (isDestroyed() ) {
			deadMario.draw(batch);
		} else {
			super.draw(batch);
		}

	}

	@Override
	public void render(float delta) {
		UIInteractiveCharacterBodyBox bb = getBodyBox();

		super.render(delta);

		UIInteractiveCharacterStateMarker state = getState();
		Vector2 pos = bb.getBody().getPosition();
		Vector2 lv = bb.getBody().getLinearVelocity();

		// =================
		// =================

		if (state.isRunning() && lv.x == 0)
			state.setX(StateEnum.STAND);

		if (state.isY(StateEnum.JUMP_DEC) && lv.y == 0)
			state.setY(StateEnum.STAND);

		if (state.isY(StateEnum.JUMP_ASC) && lv.y < 0)
			state.setY(StateEnum.JUMP_DEC);

		// ==================
		// prevent opposite keys pressed together
		// ==================
		if (Gdx.input.isKeyPressed(Input.Keys.UP) && Gdx.input.isKeyPressed(Input.Keys.DOWN))
			return;
		else if (Gdx.input.isKeyPressed(Input.Keys.RIGHT) && Gdx.input.isKeyPressed(Input.Keys.LEFT))
			return;

//		xImpulseFactor = Gdx.input.isKeyPressed(Input.Keys.CONTROL_RIGHT)
//				|| Gdx.input.isKeyPressed(Input.Keys.CONTROL_LEFT) ? 1.5f : 1;
//		xVelocityLimit = 2 * xImpulseFactor;
//		xImpulse = 10 * xImpulseFactor;
		
		xImpulseFactor = Gdx.input.isKeyPressed(Input.Keys.CONTROL_RIGHT)
				|| Gdx.input.isKeyPressed(Input.Keys.CONTROL_LEFT) ? 1.5f : 1;
		xVelocityLimit = 2 * xImpulseFactor;
		xImpulse =  getVelocity()* xImpulseFactor;
		
		
		if (isDestroyed() && !deadMario.started) {
			
			deadMario.startDeath();
			return;
		}
		
		if(deadMario.started) {
			deadMario.update(delta);
			return;
		}
		
		Vector2 world_center = bb.getBody().getWorldCenter();
		if (!state.isJumping() && Gdx.input.isKeyJustPressed(Input.Keys.UP)) {
			goJump(delta);
		}
		if ((state.isX(StateEnum.RUN_RIGHT) || state.isX(StateEnum.BREAK)) && Gdx.input.isKeyPressed(Input.Keys.LEFT)
				&& lv.x >= 0) {
			state.setX(StateEnum.BREAK);
			bb.getBody().applyLinearImpulse(new Vector2(ppm(-xImpulse / 2), 0), world_center, true);
		} else if ((state.isX(StateEnum.RUN_LEFT) || state.isX(StateEnum.BREAK))
				&& Gdx.input.isKeyPressed(Input.Keys.RIGHT) && lv.x <= 0) {
			state.setX(StateEnum.BREAK);
			bb.getBody().applyLinearImpulse(new Vector2(ppm(xImpulse / 2), 0), world_center, true);
		} else if (Gdx.input.isKeyPressed(Input.Keys.RIGHT) && lv.x <= xVelocityLimit) {
			goRight(delta);
		} else if (Gdx.input.isKeyPressed(Input.Keys.LEFT) && lv.x >= -xVelocityLimit) {
			goLeft(delta);
		} else if (lv.x == 0) {
			state.setX(StateEnum.STAND);
		}

	}

	private int[] toInts() {
		float[] f = getVertices();
		int[] ints = new int[f.length];

		for (int i = 0; i < f.length; i++) {
			ints[i] = (int) f[i];
		}
		return ints;
	}

	@Override
	public void stopXVelocity() {
		Vector2 v = getBodyBox().getBody().getLinearVelocity();
		v.x = 0f;
		getBodyBox().getBody().setLinearVelocity(v);
	}

	@Override
	public void stopYVelocity() {

	}

	@Override
	public void onInteract(UIInteractiveObject o) {

	}

	@Override
	public void goRight(float delta) {
		getState().setX(StateEnum.RUN_RIGHT);
		getBodyBox().getBody().applyLinearImpulse(new Vector2(ppm(xImpulse), 0),
				getBodyBox().getBody().getWorldCenter(), true);
	}

	@Override
	public void goLeft(float delta) {
		Vector2 pos = getBodyBox().getBody().getPosition();
		getState().setX(StateEnum.RUN_LEFT);
		if (!isAllowExceedMap()) {
			// =====================
			// prevent applying linear-impulse for mario to go far left in map <---
			if (pos.x < ppm(5))
				return;
			// =====================
		}
		getBodyBox().getBody().applyLinearImpulse(new Vector2(ppm(-xImpulse), 0),
				getBodyBox().getBody().getWorldCenter(), true);
	}

	@Override
	public void goJump(float delta) {
		UIInteractiveCharacterBodyBox bb = getBodyBox();
		Vector2 world_center = bb.getBody().getWorldCenter();
		Vector2 pos = bb.getBody().getPosition();
		Vector2 lv = bb.getBody().getLinearVelocity();
		UIInteractiveCharacterStateMarker state = getState();

//			getPlayScreen().getAssetManager().get(Utils.SOUND_JUMP, Sound.class).play();
		state.setY(StateEnum.JUMP_ASC);
		if (!isAllowExceedMap()) {
			// =====================
			// if mario has some y-linear-velocity that may cause double jump, stop him
			// =====================
			if (pos.y == 0 && lv.y == 0) {
				bb.getBody().setLinearVelocity(lv);
			}
		}
		bb.getBody().applyLinearImpulse(new Vector2(0, 4f), world_center, true);

	}

	@Override
	public void goDown() {
		// TODO Auto-generated method stub

	}

	@Override
	public void goUp() {
		// TODO Auto-generated method stub

	}

	@Override
	public UIInteractiveCharacterAtlasCoordinates getRunAtlasCoordinates() {
		return LITTLE_MARIO_RUN;
	}

	@Override
	public UIInteractiveCharacterAtlasCoordinates getJumpAtlasCoordinates() {
		return LITTLE_MARIO_JUMP;
	}

	@Override
	public UIInteractiveCharacterAtlasCoordinates getStandAtlasCoordinates() {
		return LITTLE_MARIO_STAND;
	}

	@Override
	public UIInteractiveCharacterAtlasCoordinates getBreakingAtlasCoordinates() {
		return LITTLE_MARIO_BREAKING;
	}

	@Override
	public UIInteractiveCharacterAtlasCoordinates getDestroyAtlasCoordinates() {
		return LITTLE_MARIO_DESTROYED;
	}

	@Override
	public void destroy() {
		if (isDestroyed())
			return;

		Filter f = new Filter();
		f.categoryBits = BodyBit.DESTROYED.bit();
//		f.maskBits = 0;
//		getState().setX(StateEnum.STAND);
		getBodyBox().getBodyFixture().setFilterData(f);

//		Vector2 v = getBodyBox().getBody().getPosition();
//		v.x = 0f;
//		v.y = ppm(300f);
//		getBodyBox().getBody().setLinearVelocity(v);
		getPlayScreen().queueToDestroy(getBodyBox().getBody());
	}

	@Override
	public float getVelocity() {
		return MARIO_LINEAR_VELOCITY;
	}
}
