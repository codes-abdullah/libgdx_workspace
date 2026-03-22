package codes.abdullah.gdx.mario;

import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.maps.MapObject;
import com.badlogic.gdx.maps.tiled.TiledMapTileLayer.Cell;

import codes.abdullah.gdx.api.GameMap;
import codes.abdullah.gdx.api.GameMapTile;
import codes.abdullah.gdx.api.GameObjectBitSet;
import codes.abdullah.gdx.api.GameObjectPhysics;

public class MarioGameMapTile implements GameMapTile {
	private GameMap map;
	private MapObject object;
	private Cell cell;
	private GameObjectPhysics physics;

	public MarioGameMapTile(GameMap map, MapObject mo, Cell cell, GameObjectBitSet categoryBit,
			GameObjectBitSet maskBit, GameObjectBitSet statusBit, GameObjectBitSet transformationBit) {
		this.map = map;
		this.object = mo;
		this.cell = cell;
		this.physics = new MarioGameObjectTilePhysics(this, mo, categoryBit, maskBit, statusBit, transformationBit);
	}

	@Override
	public void destroy() {

	}

	@Override
	public boolean isDestroyed() {
		return physics.getCategoryBit().is(MarioGameObjectContactBit.DESTROYED);
	}

	@Override
	public GameObjectPhysics getPhysics() {
		return physics;
	}

	@Override
	public void render(float delta) {

	}

	@Override
	public void draw(Batch batch) {

	}


	@Override
	public GameMap getGameMap() {
		return map;
	}

	@Override
	public MapObject getMapObject() {
		return object;
	}

	@Override
	public Cell getCell() {
		return cell;
	}

	@Override
	public void dispose() {
		
	}

	@Override
	public void show() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void hide() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void resume() {
		// TODO Auto-generated method stub
		
	}

}
