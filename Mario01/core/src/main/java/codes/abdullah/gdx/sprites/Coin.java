package codes.abdullah.gdx.sprites;

import com.badlogic.gdx.audio.Sound;
import com.badlogic.gdx.maps.MapObject;
import com.badlogic.gdx.maps.tiled.TiledMapTileLayer.Cell;
import com.badlogic.gdx.physics.box2d.Filter;
import com.badlogic.gdx.maps.tiled.TiledMapTileSet;

import codes.abdullah.gdx.UIInteractiveObject;
import codes.abdullah.gdx.Utils;
import codes.abdullah.gdx.screens.PlayScreen;

public class Coin extends AbstractInteractiveObject {
	private TiledMapTileSet set;
	private static final int BLANK_COIN_ID = 4;

	public Coin(PlayScreen ps, MapObject mo, Cell cell) {
		super(ps, mo, cell);
		set = ps.getMap().getTiledMap().getTileSets().getTileSet(Utils.TILESET_PALLET_01);
	}

	@Override
	public void destroy() {
		if (isDestroyed())
			return;
		if (cell.getTile().getId() == BLANK_COIN_ID) {
			playScreen.getAssetManager().get(Utils.SOUND_COIN_BUMP, Sound.class).play();
			return;
		}
		Filter f = new Filter();
		f.categoryBits = BodyBit.DESTROYED.bit();
		fixture.setFilterData(f);
//		playScreen.queueToDestroy(body);
		cell.setTile(set.getTile(BLANK_COIN_ID));		
		//==================
		playScreen.getAssetManager().get(Utils.SOUND_COIN, Sound.class).play();
		playScreen.getHud().addCoinScore();
	}
	
	@Override
	public BodyBits getBodyCategoryBits() {
		return BodyBits.of(BodyBit.COIN);
	}
	

}
