package codes.abdullah.gdx.sprites;

import com.badlogic.gdx.audio.Sound;
import com.badlogic.gdx.maps.MapObject;
import com.badlogic.gdx.maps.tiled.TiledMapTileLayer.Cell;
import com.badlogic.gdx.physics.box2d.Filter;

import codes.abdullah.gdx.UIInteractiveObject;
import codes.abdullah.gdx.Utils;
import codes.abdullah.gdx.screens.PlayScreen;

public class Brick extends AbstractInteractiveObject {

	public Brick(PlayScreen ps, MapObject mo, Cell cell) {
		super(ps, mo, cell);
	}

	@Override
	public void destroy() {
		if (isDestroyed())
			return;
		Filter f = new Filter();
		f.categoryBits = BodyBit.DESTROYED.bit();
		fixture.setFilterData(f);
		cell.setTile(null);
		playScreen.queueToDestroy(body);
		//==============
		playScreen.getAssetManager().get(Utils.SOUND_BREAK_BLOCK, Sound.class).play();
		playScreen.getHud().addBrickScore();
	}
	
	@Override
	public BodyBits getBodyCategoryBits() {
		return BodyBits.of(BodyBit.BRICK);
	}
	

}
