package codes.abdullah.gdx.api;

public interface GameObject  extends GameRender,GameDrawing, GameDispose{
	void destroy();

	boolean isDestroyed();

	GameObjectPhysics getPhysics();

}
