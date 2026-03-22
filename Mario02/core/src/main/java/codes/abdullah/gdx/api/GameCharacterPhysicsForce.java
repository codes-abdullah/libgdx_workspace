package codes.abdullah.gdx.api;

public interface GameCharacterPhysicsForce {

	float getGroundAccelerationForce();

	float getAirAccelerationForce();

	float getGroundDecelerationForce();

	float getAirDecelerationForce();

	float getGroundMaxVelocity();

	float getAirMaxVelocity();

	GameCharacter getOwner();
}