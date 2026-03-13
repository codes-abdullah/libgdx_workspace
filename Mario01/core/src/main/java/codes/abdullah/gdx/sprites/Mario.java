package codes.abdullah.gdx.sprites;

import static codes.abdullah.gdx.Utils.ppm;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.audio.Sound;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.math.Vector2;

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

	public Mario(PlayScreen ps) {
		this(ps, Utils.ATLAS_LITTLE_MARIO);
	}

	public Mario(PlayScreen ps, String textureName) {
		super(ps, textureName);
	}


	@Override
	public Vector2 getInitialPosition() {
		return new Vector2(WORLD_INITIAL_POSITION);
	}

	@Override
	public short getBodyCategoryBits() {
		return UIInteractiveObject.BIT_MARIO;
	}
	@Override
	public short getBodyMaskBits() {
		return UIInteractiveObject.BIT_GROUND | UIInteractiveObject.BIT_COIN
				| UIInteractiveObject.BIT_BRICK | UIInteractiveObject.BIT_ENEMY
				| UIInteractiveObject.BIT_OBJECT;
	}

	@Override
	public void render(float delta) {
		super.render(delta);
		UIInteractiveCharacterBodyBox bb = getBodyBox();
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

		xImpulseFactor = Gdx.input.isKeyPressed(Input.Keys.CONTROL_RIGHT) || Gdx.input.isKeyPressed(Input.Keys.CONTROL_LEFT) ? 1.5f : 1;
		xVelocityLimit = 2 * xImpulseFactor;
		xImpulse = 10 * xImpulseFactor;
		Vector2 world_center = bb.getBody().getWorldCenter();

		if (!state.isJumping() && Gdx.input.isKeyJustPressed(Input.Keys.UP)) {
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

		if ((state.isX(StateEnum.RUN_RIGHT) || state.isX(StateEnum.BREAK)) && Gdx.input.isKeyPressed(Input.Keys.LEFT)
				&& lv.x >= 0) {
			state.setX(StateEnum.BREAK);
			bb.getBody().applyLinearImpulse(new Vector2(ppm(-xImpulse/2), 0), world_center, true);
		} else if ((state.isX(StateEnum.RUN_LEFT) || state.isX(StateEnum.BREAK))
				&& Gdx.input.isKeyPressed(Input.Keys.RIGHT) && lv.x <= 0) {
			state.setX(StateEnum.BREAK);
			bb.getBody().applyLinearImpulse(new Vector2(ppm(xImpulse/2), 0), world_center, true);
		} else if (Gdx.input.isKeyPressed(Input.Keys.RIGHT) && lv.x <= xVelocityLimit) {
			moveRight(delta);
		} else if (Gdx.input.isKeyPressed(Input.Keys.LEFT) && lv.x >= -xVelocityLimit) {
			moveLeft(delta);
		} else if (lv.x == 0) {
			state.setX(StateEnum.STAND);
		}

	}

	@Override
	public void draw(Batch batch) {
		super.draw(batch);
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
	public boolean isDestroyed() {
		return false;
	}

	@Override
	public void setCategoryFilter(short categoryBits) {

	}

	@Override
	public void moveRight(float delta) {
		getState().setX(StateEnum.RUN_RIGHT);
		getBodyBox().getBody().applyLinearImpulse(new Vector2(ppm(xImpulse), 0),
				getBodyBox().getBody().getWorldCenter(), true);
	}

	@Override
	public void moveLeft(float delta) {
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

}
