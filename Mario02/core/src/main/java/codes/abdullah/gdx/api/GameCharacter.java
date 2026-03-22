package codes.abdullah.gdx.api;

import com.badlogic.gdx.graphics.g2d.Sprite;

public interface GameCharacter extends GameObject{
	@Override
	GameCharacterPhysics getPhysics();
	GameMap getGameMap();
	Sprite getSprite();
	GameCharacterSpriteCoordinates getCoordinates();
}
