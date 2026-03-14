package codes.abdullah.gdx.sprites;

import com.badlogic.gdx.maps.MapObject;
import com.badlogic.gdx.maps.tiled.TiledMapTileLayer.Cell;

import codes.abdullah.gdx.UIInteractiveObject;
import codes.abdullah.gdx.screens.PlayScreen;

public class Pipe extends AbstractInteractiveObject {

	public Pipe(PlayScreen ps, MapObject mo, Cell cell) {
		super(ps, mo, cell);
	}

	@Override
	public void onInteract(UIInteractiveObject o) {
		//override super and do nothing
	}
	
	@Override
	public BodyBits getBodyCategoryBits() {
		return BodyBits.of(BodyBit.OBJECT);
	}
	
	
}
