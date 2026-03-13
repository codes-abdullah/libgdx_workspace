package codes.abdullah.gdx.sprites;

import static codes.abdullah.gdx.Utils.ppm;

import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.Body;

import codes.abdullah.gdx.UIInteractiveCharacterAtlasCoordinates;
import codes.abdullah.gdx.UIInteractiveCharacterStateMarker.StateEnum;
import codes.abdullah.gdx.Utils;
import codes.abdullah.gdx.screens.PlayScreen;

public class Goomba extends AbstractCharacter {
	private final float xImpulse = 4;
	private static final Vector2 WORLD_INITIAL_POSITION = new Vector2(50, 300);
	private static final UIInteractiveCharacterAtlasCoordinates GOOMBA_RUN = new UIInteractiveCharacterAtlasCoordinates(
			Utils.ATLAS_GOOMBA, 0, 16, 16, 2);

	public Goomba(PlayScreen ps) {
		super(ps, Utils.ATLAS_GOOMBA);
	}

	@Override
	public void render(float delta) {
		super.render(delta);
//		moveRight(delta);
	}

	@Override
	public Vector2 getInitialPosition() {
		return new Vector2(WORLD_INITIAL_POSITION);
	}

	@Override
	public short getBodyCategoryBits() {
		return AbstractInteractiveObject.BIT_ENEMY;
	}

	@Override
	public short getBodyMaskBits() {
		return AbstractInteractiveObject.BIT_GROUND | AbstractInteractiveObject.BIT_BRICK
				| AbstractInteractiveObject.BIT_MARIO | AbstractInteractiveObject.BIT_OBJECT;
	}

	@Override
	public void moveRight(float delta) {
		getState().setX(StateEnum.RUN_RIGHT);
		Body b2d = getBodyBox().getBody();
		if (b2d.getLinearVelocity().x < 0.8)
			getBodyBox().getBody().applyLinearImpulse(new Vector2(ppm(xImpulse), 0),
					getBodyBox().getBody().getWorldCenter(), true);
	}

	@Override
	public void moveLeft(float delta) {
		getState().setX(StateEnum.RUN_RIGHT);
		Body b2d = getBodyBox().getBody();
		if (b2d.getLinearVelocity().x < 0.8)
			getBodyBox().getBody().applyLinearImpulse(new Vector2(ppm(-xImpulse), 0),
					getBodyBox().getBody().getWorldCenter(), true);
	}

	@Override
	public UIInteractiveCharacterAtlasCoordinates getRunAtlasCoordinates() {
		return GOOMBA_RUN;
	}

	@Override
	public UIInteractiveCharacterAtlasCoordinates getJumpAtlasCoordinates() {
		return null;
	}

	@Override
	public UIInteractiveCharacterAtlasCoordinates getStandAtlasCoordinates() {
		return GOOMBA_RUN;
	}

	@Override
	public UIInteractiveCharacterAtlasCoordinates getBreakingAtlasCoordinates() {
		// TODO Auto-generated method stub
		return null;
	}
}
