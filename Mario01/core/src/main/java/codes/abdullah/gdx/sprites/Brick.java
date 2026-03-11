package codes.abdullah.gdx.sprites;

import com.badlogic.gdx.audio.Sound;
import com.badlogic.gdx.maps.MapObject;
import com.badlogic.gdx.maps.tiled.TiledMapTileLayer.Cell;

import codes.abdullah.gdx.Utils;
import codes.abdullah.gdx.screens.PlayScreen;

public class Brick extends InteractiveTileObject {

	public Brick(PlayScreen ps, MapObject mo, Cell cell) {
		super(ps, mo, cell);
		setCategoryFilter(BIT_BRICK);
	}

	@Override
	public void onHeadHit(Mario m) {
		super.onHeadHit(m);
		playScreen.assetManager.get(Utils.SOUND_BREAK_BLOCK, Sound.class).play();
		playScreen.hud.addBrickScore();
	}

}
