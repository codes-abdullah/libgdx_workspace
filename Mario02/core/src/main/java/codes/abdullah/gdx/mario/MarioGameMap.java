package codes.abdullah.gdx.mario;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Supplier;

import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.maps.MapGroupLayer;
import com.badlogic.gdx.maps.MapLayer;
import com.badlogic.gdx.maps.MapLayers;
import com.badlogic.gdx.maps.MapObject;
import com.badlogic.gdx.maps.MapObjects;
import com.badlogic.gdx.maps.objects.RectangleMapObject;
import com.badlogic.gdx.maps.tiled.TiledMap;
import com.badlogic.gdx.maps.tiled.TiledMapImageLayer;
import com.badlogic.gdx.maps.tiled.TiledMapRenderer;
import com.badlogic.gdx.maps.tiled.TiledMapTileLayer;
import com.badlogic.gdx.maps.tiled.TiledMapTileLayer.Cell;
import com.badlogic.gdx.maps.tiled.TmxMapLoader;
import com.badlogic.gdx.maps.tiled.renderers.OrthogonalTiledMapRenderer;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.viewport.Viewport;

import codes.abdullah.gdx.api.GameCamera;
import codes.abdullah.gdx.api.GameCharacter;
import codes.abdullah.gdx.api.GameCharacterPhysics;
import codes.abdullah.gdx.api.GameHud;
import codes.abdullah.gdx.api.GameMap;
import codes.abdullah.gdx.api.GameMapTile;
import codes.abdullah.gdx.api.GameScreen;
import codes.abdullah.gdx.api.GameWorld;
import codes.abdullah.gdx.mario.character.Mario;

public class MarioGameMap implements GameMap {
	private Rectangle bounds;
	private TiledMap tiledMap;
	private OrthogonalTiledMapRenderer tiledRenderer;
	private GameWorld world;
	private Map<Class<GameMapTile>, List<GameMapTile>> loaded;
	private GameCharacter player;
	private List<GameCharacter> enemies;

	public MarioGameMap(GameWorld world, String map_path) {
		this.world = world;
		GameScreen screen = world.getScreen();
		TmxMapLoader mapLoader = new TmxMapLoader();
		this.tiledMap = mapLoader.load(map_path);
		this.tiledRenderer = new OrthogonalTiledMapRenderer(tiledMap, screen.ppm(1));
		int mapWidth = tiledMap.getProperties().get("width", Integer.class)
				* tiledMap.getProperties().get("tilewidth", Integer.class);
		int mapHeight = tiledMap.getProperties().get("height", Integer.class)
				* tiledMap.getProperties().get("tileheight", Integer.class);
		this.bounds = new Rectangle(0, 0, screen.ppm(mapWidth), screen.ppm(mapHeight));
		
		enemies = new ArrayList<GameCharacter>();
		player = new Mario(this);
	}

	@Override
	public GameCharacter getPlayer() {
		return player;
	}

	@Override
	public List<GameCharacter> getEnemies() {
		return enemies;
	}

	@Override
	public Map<Class<GameMapTile>, List<GameMapTile>> getLoaded() {
		return loaded;
	}

	@Override
	public void render(float delta) {
		GameCamera gameCamera = world.getScreen().getGameCamera();
		OrthographicCamera cam = (OrthographicCamera) gameCamera.getCamera();
		tiledRenderer.setView(cam);
		tiledRenderer.render();
		// ============
		player.render(delta);
		gameCamera.follow(player);
	}

	@Override
	public void draw(Batch batch) {
		batch.begin();
		player.draw(batch);
		batch.end();
	}

	@Override
	public Rectangle getBounds() {
		return bounds;
	}

	@Override
	public TiledMap getTiledMap() {
		return tiledMap;
	}

	@Override
	public TiledMapRenderer getTiledMapRenderer() {
		return tiledRenderer;
	}

	@Override
	public GameWorld getGameWorld() {
		return world;
	}

	@Override
	public void setInitialPosition(GameCamera camera) {
		OrthographicCamera cam = (OrthographicCamera) world.getScreen().getGameCamera().getCamera();
		Viewport viewport = world.getScreen().getGameCamera().getViewport();
		// =====================
		// to center the cam to map Y axis, the map Y-center is mapHeight /2, and the
		// Y-center of upper part is (mapHeight + (mapHeight /2)) / 2
		// =====================

		// =====================
		// why no ppm for the viewport.getWorldWidth()/2? because already did when
		// initial the viewport instance
		// =====================
		Vector3 v = new Vector3(viewport.getWorldWidth() / 2, (bounds.height + (bounds.height / 2)) / 2, 0);
		cam.position.set(v);
	}

	@Override
	public void dispose() {
		tiledMap.dispose();
		tiledRenderer.dispose();
		player.dispose();
		for (GameCharacter e : enemies) {
			e.dispose();
		}
	}

	/**
	 * Singleton method to create all interactive-objects by type and collect them
	 * in a list
	 */
	public static <T extends GameMapTile> List<T> loadTilesByClass(GameMap owner, Class<T> cls) {
		List<T> l = new ArrayList<>();
		try {
			// ===========================
			final String name = getLayerName(cls);
			// ===========================
			MapLayers mls = owner.getTiledMap().getLayers();
			MapLayer ml = mls.get(name);
			TiledMapTileLayer tmtl = (TiledMapTileLayer) mls.get(MarioKeys.TAIL_LAYER_GRAPHIC);

			if (isObjectLayer(ml)) {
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

					Constructor<T> c = cls.getConstructor(GameMap.class, MapObject.class, Cell.class);
					l.add(c.newInstance(owner, mo, cell));
				}
			}
		} catch (SecurityException | InstantiationException | IllegalAccessException | IllegalArgumentException
				| InvocationTargetException | NoSuchMethodException e) {
			throw new RuntimeException(e);
		}
		return Collections.unmodifiableList(l);
	}

	/**
	 * split the given class name and return last word in lower case, e.g:
	 * MarioGameMapTileCoin -> coin
	 */
	private static <T extends GameMapTile> String getLayerName(Class<T> cls) {
		String name = cls.getSimpleName();
		// split camel-case words by upper-case letters
		// e.g: MarioGameMapTileCoin -> [Mario, Game, Map, Tile, Coin]
		String[] parts = name.split("(?<=[a-z])(?=[A-Z])");
		return parts[parts.length - 1].toLowerCase();
	}

	public static boolean isObjectLayer(MapLayer ml) {
		return !(ml instanceof TiledMapTileLayer) && !(ml instanceof TiledMapImageLayer)
				&& !(ml instanceof MapGroupLayer);
	}
	
	
	@SuppressWarnings("unchecked")
	@Override
	public void show() {
		loaded = new HashMap<>();
		// =============
		Class<GameMapTile>[] tiles = new Class[] { MarioGameMapTileGround.class,
				MarioGameMapTilePipe.class, MarioGameMapTileCoin.class,
				MarioGameMapTileBrick.class 
		};
		for (Class<GameMapTile> cls : tiles) {
			List<GameMapTile> tilesList = loadTilesByClass(this, cls);
			loaded.put(cls, tilesList);
			
			for (GameMapTile tile : tilesList) {
				tile.show();
			}
		}
		// =============
		player.show();
		
		GameCharacterPhysics physics = player.getPhysics();
		Supplier<String> transformationBitSupplier = () -> "tra: " + physics.getTransformationBit();
		Supplier<String> statusBitSupplier = () -> "sta: " + physics.getStatusBit();
		Supplier<String> contactBitSupplier = () -> "con: " + physics.getContactBit();

		GameHud debugHud = world.getScreen().getGameHudDebug();
		debugHud.add("tra", transformationBitSupplier);
		debugHud.add("sta", statusBitSupplier);	
		debugHud.add("con", contactBitSupplier);	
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
