package codes.abdullah.gdx.mario.character;

import com.badlogic.gdx.math.Vector2;

import codes.abdullah.gdx.api.GameCharacterPhysics;
import codes.abdullah.gdx.api.GameMap;
import codes.abdullah.gdx.mario.MarioGameCharacter;
import codes.abdullah.gdx.mario.MarioGameCharacterSpriteCoordinates;
import codes.abdullah.gdx.mario.MarioKeys;

public class Mario extends MarioGameCharacter {
	private static final Vector2 INITIAL_POSITION = new Vector2(30, 300);
	private static final Vector2 WORLD_INITIAL_POSITION = new Vector2(30, 300);
	private static final MarioGameCharacterSpriteCoordinates LITTLE_MARIO_RUN = new MarioGameCharacterSpriteCoordinates(
			MarioKeys.ATLAS_LITTLE_MARIO, 1, 16, 16, 3, INITIAL_POSITION);
	private static final MarioGameCharacterSpriteCoordinates LITTLE_MARIO_JUMP = new MarioGameCharacterSpriteCoordinates(
			MarioKeys.ATLAS_LITTLE_MARIO, 5, 16, 16, 1, INITIAL_POSITION);
	private static final MarioGameCharacterSpriteCoordinates LITTLE_MARIO_STAND = new MarioGameCharacterSpriteCoordinates(
			MarioKeys.ATLAS_LITTLE_MARIO, 0, 16, 16, 1, INITIAL_POSITION);
	private static final MarioGameCharacterSpriteCoordinates LITTLE_MARIO_BREAKING = new MarioGameCharacterSpriteCoordinates(
			MarioKeys.ATLAS_LITTLE_MARIO, 4, 16, 16, 1, INITIAL_POSITION);
	private static final MarioGameCharacterSpriteCoordinates LITTLE_MARIO_DESTROYED = new MarioGameCharacterSpriteCoordinates(
			MarioKeys.ATLAS_LITTLE_MARIO, 6, 16, 16, 1, INITIAL_POSITION);

	private GameCharacterPhysics physics;

	public Mario(GameMap map) {
		super(map, LITTLE_MARIO_RUN);
		this.physics = new MarioPhysics(this);
	}

	@Override
	public GameCharacterPhysics getPhysics() {
		return physics;
	}
}
