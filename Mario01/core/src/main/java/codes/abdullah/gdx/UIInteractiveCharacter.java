package codes.abdullah.gdx;

import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.math.Vector2;

import codes.abdullah.gdx.screens.PlayScreen;

public interface UIInteractiveCharacter extends UIInteractiveObject {
	void render(float delta);

	void draw(Batch batch);

	void goRight(float delta);

	void goLeft(float delta);
	
	void goJump(float delta);
	
	void goDown(float delta);
	
	void goUp(float delta);

	void stopXVelocity();

	void stopYVelocity();

	UIInteractiveCharacterStateMarker getState();

	PlayScreen getPlayScreen();

	Sprite getSprite();

	public UIInteractiveCharacterBodyBox getBodyBox();

	float getVelocity();
	
	float getRunFrameDuration();
	
	float getJumpFrameDuration();
	float getBreakFrameDuration();
	float getStandFrameDuration();
	float getDieFrameDuration();
	

	Vector2 getInitialPosition();

	UIInteractiveCharacterAtlasCoordinates getRunAtlasCoordinates();

	UIInteractiveCharacterAtlasCoordinates getJumpAtlasCoordinates();

	UIInteractiveCharacterAtlasCoordinates getStandAtlasCoordinates();
	
	UIInteractiveCharacterAtlasCoordinates getDestroyAtlasCoordinates();

	UIInteractiveCharacterAtlasCoordinates getBreakingAtlasCoordinates();

	void follow(OrthographicCamera cam);
}
