package codes.abdullah.gdx.mario;

import com.badlogic.gdx.audio.Sound;
import com.badlogic.gdx.maps.MapObject;
import com.badlogic.gdx.maps.tiled.TiledMapTileLayer.Cell;
import com.badlogic.gdx.physics.box2d.Filter;

import codes.abdullah.gdx.api.GameMap;
import codes.abdullah.gdx.api.GameObjectBitSet;
import codes.abdullah.gdx.api.GameObjectPhysics;
import codes.abdullah.gdx.api.GameScreen;
import codes.abdullah.gdx.api.GameWorld;

public class MarioGameMapTileBrick extends MarioGameMapTile {
	private static final float SCORE = 50f;
	private static final GameObjectBitSet CATEGORY_BIT = MarioGameObjectContactBitSet.of(MarioGameObjectContactBit.GROUND);
	private static final GameObjectBitSet MASK_BIT = MarioGameObjectContactBitSet
			.of(MarioGameObjectContactBitRepository.INSTANCE.getAll()).not(CATEGORY_BIT);

	private static final GameObjectBitSet STATUS_BIT = MarioGameObjectStatusBitSet.of(MarioGameObjectStatusBit.STATIC);
	private static final GameObjectBitSet TRANSFORMATION_BIT = MarioGameObjectTransformationBitSet.of(MarioGameObjectTransformationBit.IDEAL);

	public MarioGameMapTileBrick(GameMap owner, MapObject object, Cell cell) {
		super(owner, object, cell, CATEGORY_BIT, MASK_BIT, STATUS_BIT, TRANSFORMATION_BIT);
	}

	@Override
	public void destroy() {
		if (isDestroyed())
			return;
		GameScreen screen = getGameMap().getGameWorld().getScreen();
		GameObjectPhysics physics = getPhysics();
		GameWorld world = screen.getGameWorld();
		Cell cell = getCell();
		Filter f = new Filter();
		f.categoryBits = MarioGameObjectContactBit.DESTROYED.bit();
		physics.getFixture().setFilterData(f);
		cell.setTile(null);
		world.destroy(physics);
		// ==============
		screen.getAssetManager().get(MarioKeys.SOUND_BREAK_BLOCK, Sound.class).play();
		screen.getGameHud().add(null, SCORE);
	}
}
