package codes.abdullah.gdx.api;

import com.badlogic.gdx.graphics.Camera;
import com.badlogic.gdx.utils.viewport.Viewport;

public interface GameCamera extends GameRender{
	Camera getCamera();

	Viewport getViewport();
	
	void resize(int width, int height);
	
	void follow(GameCharacter gc);
	
	GameScreen getScreen();
}
