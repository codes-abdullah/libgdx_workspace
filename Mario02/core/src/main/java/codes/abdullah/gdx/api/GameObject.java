package codes.abdullah.gdx.api;

public interface GameObject  extends GameView{
	void destroy();

	boolean isDestroyed();

	GameObjectPhysics getPhysics();

	
}
