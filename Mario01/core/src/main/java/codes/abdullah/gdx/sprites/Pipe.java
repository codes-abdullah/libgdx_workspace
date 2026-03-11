package codes.abdullah.gdx.sprites;

import com.badlogic.gdx.maps.MapObject;
import com.badlogic.gdx.maps.tiled.TiledMapTileLayer.Cell;

import codes.abdullah.gdx.screens.PlayScreen;

public class Pipe extends InteractiveTileObject {

	public Pipe(PlayScreen ps, MapObject mo, Cell cell) {
		super(ps, mo, cell);
	}

	@Override
	public void onHeadHit(Mario m) {
		//override super and do nothing
	}
}
