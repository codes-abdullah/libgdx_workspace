package codes.abdullah.gdx.api;

import com.badlogic.gdx.math.Vector2;

public interface GameCharacterSpriteCoordinates {
	int getIndex();

	String getName();

	int getWidth();

	int getHeight();

	int getCount();
	
//	GameCharacter getOwner();
	
	Vector2 getInitialPosition();
}
