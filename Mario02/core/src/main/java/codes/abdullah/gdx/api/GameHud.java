package codes.abdullah.gdx.api;

public interface GameHud extends GameRender, GameDispose, GameDrawing{
	void add(String key, Object value);
	void remove(String key);
	GameScreen getScreen();
	
}
