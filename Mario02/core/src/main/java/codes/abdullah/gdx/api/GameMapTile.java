package codes.abdullah.gdx.api;

import com.badlogic.gdx.maps.MapObject;
import com.badlogic.gdx.maps.tiled.TiledMapTileLayer.Cell;

public interface GameMapTile extends GameObject {
	GameMap getGameMap();

	MapObject getMapObject();

	Cell getCell();
	
}
