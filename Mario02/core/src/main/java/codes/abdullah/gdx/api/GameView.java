package codes.abdullah.gdx.api;

import com.badlogic.gdx.graphics.g2d.Batch;

public interface GameView extends GameRender{
	 void show();

	 void hide();

	void resume();
	
	void draw(Batch batch);
	
	void dispose();
}
