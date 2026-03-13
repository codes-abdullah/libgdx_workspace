package codes.abdullah.gdx.sprites;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import com.badlogic.gdx.maps.MapLayer;
import com.badlogic.gdx.maps.MapLayers;
import com.badlogic.gdx.maps.MapObject;
import com.badlogic.gdx.maps.MapObjects;
import com.badlogic.gdx.maps.objects.RectangleMapObject;
import com.badlogic.gdx.maps.tiled.TiledMap;
import com.badlogic.gdx.maps.tiled.TiledMapTileLayer;
import com.badlogic.gdx.maps.tiled.TiledMapTileLayer.Cell;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.physics.box2d.Body;
import com.badlogic.gdx.physics.box2d.Filter;
import com.badlogic.gdx.physics.box2d.Fixture;
import com.badlogic.gdx.utils.Array;

import codes.abdullah.gdx.UIInteractiveCharacter;
import codes.abdullah.gdx.UIInteractiveObject;
import codes.abdullah.gdx.Utils;
import codes.abdullah.gdx.screens.PlayScreen;

public abstract class AbstractInteractiveObject implements UIInteractiveObject{
	public static final short BIT_GROUND = 1;
	public static final short BIT_MARIO = 2;
	public static final short BIT_BRICK = 4;
	public static final short BIT_COIN = 8;
	public static final short BIT_DESTROYED = 16;
	public static final short BIT_OBJECT = 32;
	public static final short BIT_ENEMY = 64;
	
	
	public Body body;
	public Fixture fixture;
	public MapObject mapObject;
	public PlayScreen playScreen;
	public Cell cell;
	public Rectangle rect;
	public int headContactCount;

	public AbstractInteractiveObject(PlayScreen ps, MapObject mo, Cell cell) {
		this.body = Utils.createStaticBody(ps.getWorld(), mo);
		this.playScreen = ps;
		this.mapObject = mo;
		Array<Fixture> arr = body.getFixtureList();
		if (arr.size != 1)
			throw new IllegalStateException();
		this.fixture = arr.get(0);
		this.fixture.setUserData(this);
		this.cell = cell;
	}


	@Override
	public void onInteract(UIInteractiveObject m) {
		if (isDestroyed())
			return;
		if(m instanceof UIInteractiveCharacter) {
			UIInteractiveCharacter c = (UIInteractiveCharacter)m;
			c.stopXVelocity();
		}
		setCategoryFilter(BIT_DESTROYED);
		cell.setTile(null);
		playScreen.queueToDestroy(body);			
	}

	@Override
	public boolean isDestroyed() {
		return (fixture.getFilterData().categoryBits & BIT_DESTROYED) == BIT_DESTROYED;
	}

	@Override
	public void setCategoryFilter(short categoryBits) {
		Filter f = new Filter();
		f.categoryBits = categoryBits;
		fixture.setFilterData(f);
	}

	

	/**
	 * Singleton method to create all interactive-objects by type and collect them
	 * in a list
	 */
	public static <T extends AbstractInteractiveObject> List<T> getByClass(PlayScreen ps, TiledMap map, Class<T> cls) {
		List<T> l = new ArrayList<>();
		try {
			// ===========================
			final String name = cls.getSimpleName().toLowerCase();
			// ===========================
			MapLayers mls = map.getLayers();
			MapLayer ml = mls.get(name);
			TiledMapTileLayer tmtl = (TiledMapTileLayer) mls.get(Utils.TAIL_LAYER_GRAPHIC);

			if (Utils.isObjectLayer(ml)) {
				MapObjects mos = ml.getObjects();
				Array<RectangleMapObject> arr = mos.getByType(RectangleMapObject.class);
				for (MapObject mo : arr) {
					RectangleMapObject rmo = (RectangleMapObject) mo;
					Rectangle r = (Rectangle) rmo.getRectangle();
					int x = ((int) r.x);
					// ==============
					// flip Y axis in map (pixels)
					// ==============

					int y = ((int) r.y);

					// ==============
					// convert pixels to indexes
					// ==============
					int xIndex = x / tmtl.getTileWidth();
					int yIndex = y / tmtl.getTileHeight();

					Cell cell = tmtl.getCell(xIndex, yIndex);

					Constructor<T> c = cls.getConstructor(PlayScreen.class, MapObject.class, Cell.class);
					l.add(c.newInstance(ps, mo, cell));
				}
			}
		} catch (SecurityException | InstantiationException | IllegalAccessException | IllegalArgumentException
				| InvocationTargetException | NoSuchMethodException e) {
			throw new RuntimeException(e);
		}
		return Collections.unmodifiableList(l);
	}
}
