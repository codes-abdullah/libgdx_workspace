package codes.abdullah.gdx.api;

public interface GameHud extends GameView{
	void add(String key, Object value);
	void remove(String key);
	GameScreen getScreen();
	
}
