package codes.abdullah.gdx.mario.character;

import codes.abdullah.gdx.api.GameCharacter;
import codes.abdullah.gdx.api.GameCharacterPhysicsForce;
import codes.abdullah.gdx.api.GameScreen;
import codes.abdullah.gdx.mario.MarioGameCharacterPhysics;
import codes.abdullah.gdx.mario.MarioGameCharacterPhysicsForce;
import codes.abdullah.gdx.mario.MarioGameObjectContactBit;
import codes.abdullah.gdx.mario.MarioGameObjectContactBitRepository;
import codes.abdullah.gdx.mario.MarioGameObjectContactBitSet;

public class MarioPhysics extends MarioGameCharacterPhysics {
	private static final float GROUND_MAX_VELOCITY = 150f;
	private static final float AIR_MAX_VELOCITY = 50f;
	private static final float GROUND_ACCELERATION_FORCE = 600f;
	private static final float AIR_ACCELERATION_FORCE = 600f;
	private static final float GROUND_DECELERATION_FORCE = 1000f;
	private static final float AIR_DECELERATION_FORCE = 300f;

	public MarioPhysics(GameCharacter owner) {
		super(owner, MarioGameObjectContactBitSet.of(MarioGameObjectContactBit.MARIO), MarioGameObjectContactBitSet
				.of(MarioGameObjectContactBitRepository.INSTANCE.getAll()).not(MarioGameObjectContactBit.MARIO),
				newForce(owner));
	}

	private static GameCharacterPhysicsForce newForce(GameCharacter owner) {
		GameScreen s = owner.getGameMap().getGameWorld().getScreen();
		return new MarioGameCharacterPhysicsForce(owner, s.ppm(GROUND_ACCELERATION_FORCE),
				s.ppm(AIR_ACCELERATION_FORCE), s.ppm(GROUND_DECELERATION_FORCE), s.ppm(AIR_DECELERATION_FORCE),
				s.ppm(GROUND_MAX_VELOCITY), s.ppm(AIR_MAX_VELOCITY));
	}
}
