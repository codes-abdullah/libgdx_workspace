package codes.abdullah.gdx.mario;

import com.badlogic.gdx.audio.Sound;
import com.badlogic.gdx.maps.MapObject;
import com.badlogic.gdx.maps.tiled.TiledMapTileLayer.Cell;
import com.badlogic.gdx.maps.tiled.TiledMapTileSet;
import com.badlogic.gdx.physics.box2d.Filter;

import codes.abdullah.gdx.api.GameMap;
import codes.abdullah.gdx.api.GameObjectBitSet;
import codes.abdullah.gdx.api.GameObjectPhysics;
import codes.abdullah.gdx.api.GameScreen;

public class MarioGameMapTileCoin extends MarioGameMapTile {
	private static final float SCORE = 200f;
	private static final int BLANK_COIN_ID = 4;
	private static final GameObjectBitSet CATEGORY_BIT = MarioGameObjectContactBitSet.of(MarioGameObjectContactBit.COIN);
	private static final GameObjectBitSet MASK_BIT = MarioGameObjectContactBitSet
			.of(MarioGameObjectContactBitRepository.INSTANCE.getAll()).not(CATEGORY_BIT);

	private static final GameObjectBitSet STATUS_BIT = MarioGameObjectStatusBitSet.of(MarioGameObjectStatusBit.STATIC);
	private static final GameObjectBitSet TRANSFORMATION_BIT = MarioGameObjectTransformationBitSet.of(MarioGameObjectTransformationBit.IDEAL);

	public MarioGameMapTileCoin(GameMap owner, MapObject object, Cell cell) {
		super(owner, object, cell, CATEGORY_BIT, MASK_BIT, STATUS_BIT, TRANSFORMATION_BIT);
	}

	@Override
	public void destroy() {
		if (isDestroyed())
			return;
		GameScreen screen= getGameMap().getGameWorld().getScreen();
		GameObjectPhysics physics = getPhysics();
		Cell cell = getCell();
		if (cell.getTile().getId() == BLANK_COIN_ID) {
			screen.getAssetManager().get(MarioKeys.SOUND_COIN_BUMP, Sound.class).play();
			return;
		}
		Filter f = new Filter();
		f.categoryBits = MarioGameObjectContactBit.DESTROYED.bit();
		physics.getFixture().setFilterData(f);

		TiledMapTileSet set = getGameMap().getTiledMap().getTileSets().getTileSet(MarioKeys.TILESET_PALLET_01);
		cell.setTile(set.getTile(BLANK_COIN_ID));
		// ==================
		screen.getAssetManager().get(MarioKeys.SOUND_COIN, Sound.class).play();
		screen.getGameHud().add(null, SCORE);
	}

	

}
