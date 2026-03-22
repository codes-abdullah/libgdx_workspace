package codes.abdullah.gdx.api;

import com.badlogic.gdx.physics.box2d.Box2DDebugRenderer;
import com.badlogic.gdx.physics.box2d.World;

public interface GameWorld extends GameDispose, GameRender, GameDrawing{
	World getWorld();

	/**
	 * Queue to destroy bodies to be destroyed
	 */
	public void destroy(GameObjectPhysics p);

	GameScreen getScreen();
	Box2DDebugRenderer getDebugRenderer();
	GameMap getGameMap();
}
