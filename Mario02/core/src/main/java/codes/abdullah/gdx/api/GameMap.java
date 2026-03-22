package codes.abdullah.gdx.api;

import java.util.List;
import java.util.Map;

import com.badlogic.gdx.maps.tiled.TiledMap;
import com.badlogic.gdx.maps.tiled.TiledMapRenderer;
import com.badlogic.gdx.math.Rectangle;

public interface GameMap extends GameDispose, GameDrawing, GameRender {

	Rectangle getBounds();

	TiledMap getTiledMap();

	TiledMapRenderer getTiledMapRenderer();

	GameWorld getGameWorld();

	void setInitialPosition(GameCamera camera);

	Map<Class<GameMapTile>, List<GameMapTile>> getLoaded();

	List<GameCharacter> getEnemies();

	GameCharacter getPlayer();
}
