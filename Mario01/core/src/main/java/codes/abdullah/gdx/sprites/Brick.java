package codes.abdullah.gdx.sprites;

import com.badlogic.gdx.audio.Sound;
import com.badlogic.gdx.maps.MapObject;
import com.badlogic.gdx.maps.tiled.TiledMapTileLayer.Cell;

import codes.abdullah.gdx.UIInteractiveObject;
import codes.abdullah.gdx.Utils;
import codes.abdullah.gdx.screens.PlayScreen;

public class Brick extends AbstractInteractiveObject {

	public Brick(PlayScreen ps, MapObject mo, Cell cell) {
		super(ps, mo, cell);
	}

	@Override
	public void onInteract(UIInteractiveObject o) {
		super.onInteract(o);
		playScreen.getAssetManager().get(Utils.SOUND_BREAK_BLOCK, Sound.class).play();
		playScreen.getHud().addBrickScore();
	}
	
	@Override
	public BodyBits getBodyCategoryBits() {
		return BodyBits.of(BodyBit.BRICK);
	}
	

}
