package codes.abdullah.gdx.api;

public interface GameCharacterPhysics extends GameObjectPhysics{
	@Override
	GameCharacter getOwner();
	GameCharacterPhysicsForce getPhysicsForce();
	
	
}
