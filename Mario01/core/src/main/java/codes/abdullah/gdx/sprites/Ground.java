package codes.abdullah.gdx.sprites;

import com.badlogic.gdx.maps.MapObject;
import com.badlogic.gdx.maps.tiled.TiledMapTileLayer.Cell;

import codes.abdullah.gdx.screens.PlayScreen;

public class Ground extends InteractiveTileObject {

	public Ground(PlayScreen ps, MapObject mo, Cell cell) {
		super(ps, mo, cell);
	}

	@Override
	public void onHeadHit(Mario m) {
		//override super and do nothing
	}
}
