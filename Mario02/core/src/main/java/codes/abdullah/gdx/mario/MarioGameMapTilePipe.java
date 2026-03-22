package codes.abdullah.gdx.mario;

import com.badlogic.gdx.maps.MapObject;
import com.badlogic.gdx.maps.tiled.TiledMapTileLayer.Cell;

import codes.abdullah.gdx.api.GameMap;
import codes.abdullah.gdx.api.GameObjectBitSet;

public class MarioGameMapTilePipe extends MarioGameMapTile {

	private static final GameObjectBitSet CATEGORY_BIT = MarioGameObjectContactBitSet.of(MarioGameObjectContactBit.PIPE);
	private static final GameObjectBitSet MASK_BIT = MarioGameObjectContactBitSet
			.of(MarioGameObjectContactBitRepository.INSTANCE.getAll()).not(CATEGORY_BIT);

	private static final GameObjectBitSet STATUS_BIT = MarioGameObjectStatusBitSet.of(MarioGameObjectStatusBit.STATIC);
	private static final GameObjectBitSet TRANSFORMATION_BIT = MarioGameObjectTransformationBitSet.of(MarioGameObjectTransformationBit.IDEAL);

	public MarioGameMapTilePipe(GameMap owner, MapObject object, Cell cell) {
		super(owner, object, cell, CATEGORY_BIT, MASK_BIT, STATUS_BIT, TRANSFORMATION_BIT);
	}

}
