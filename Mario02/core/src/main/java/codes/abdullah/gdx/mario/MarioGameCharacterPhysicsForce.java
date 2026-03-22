package codes.abdullah.gdx.mario;

import codes.abdullah.gdx.api.GameCharacter;
import codes.abdullah.gdx.api.GameCharacterPhysicsForce;

public class MarioGameCharacterPhysicsForce implements GameCharacterPhysicsForce {
	private GameCharacter owner;
	private float groundAccelerationForce;
	private float airAccelerationForce;

	private float groundDecelerationForce;
	private float airDecelerationForce;

	private float groundMaxVelocity;
	private float airMaxVelocity;

	public MarioGameCharacterPhysicsForce(GameCharacter owner, float groundAcc, float airAcc, float groundDec,
			float airDec, float groundMaxVel, float airMaxVel) {
		this.owner = owner;
		this.groundAccelerationForce = groundAcc;
		this.airAccelerationForce = airAcc;

		this.groundDecelerationForce = groundDec;
		this.airDecelerationForce = airDec;

		this.groundMaxVelocity = groundMaxVel;
		this.airMaxVelocity = airMaxVel;
	}

	@Override
	public float getGroundAccelerationForce() {
		return groundAccelerationForce;
	}

	@Override
	public float getAirAccelerationForce() {
		return airAccelerationForce;
	}

	@Override
	public float getGroundDecelerationForce() {
		return groundDecelerationForce;
	}

	@Override
	public float getAirDecelerationForce() {
		return airDecelerationForce;
	}

	@Override
	public float getGroundMaxVelocity() {
		return groundMaxVelocity;
	}

	@Override
	public float getAirMaxVelocity() {
		return airMaxVelocity;
	}

	@Override
	public GameCharacter getOwner() {
		return owner;
	}
}