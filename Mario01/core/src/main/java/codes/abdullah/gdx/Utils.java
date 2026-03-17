package codes.abdullah.gdx;

import com.badlogic.gdx.maps.MapGroupLayer;
import com.badlogic.gdx.maps.MapLayer;
import com.badlogic.gdx.maps.MapObject;
import com.badlogic.gdx.maps.MapObjects;
import com.badlogic.gdx.maps.objects.RectangleMapObject;
import com.badlogic.gdx.maps.tiled.TiledMapImageLayer;
import com.badlogic.gdx.maps.tiled.TiledMapTileLayer;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.Body;
import com.badlogic.gdx.physics.box2d.BodyDef;
import com.badlogic.gdx.physics.box2d.BodyDef.BodyType;
import com.badlogic.gdx.physics.box2d.FixtureDef;
import com.badlogic.gdx.physics.box2d.PolygonShape;
import com.badlogic.gdx.physics.box2d.World;
import com.badlogic.gdx.utils.Array;

import codes.abdullah.gdx.sprites.AbstractInteractiveObject;
import codes.abdullah.gdx.sprites.BodyBit;
import codes.abdullah.gdx.sprites.BodyBits;

public class Utils {

	public static final String TAIL_LAYER_GRAPHIC = "graphic";
	public static final String TILE_LAYER_BACKGROUND = "background";
	public static final String ATLAS_LITTLE_MARIO = "little_mario";
	public static final String ATLAS_GOOMBA = "goomba";
	public static final String TILESET_PALLET_01 = "pallet_01";
	// ==========================
	public static final String DIR_SOUND = "mario/sound/";
	public static final String DIR_MUSIC = "mario/music/";
	public static final String MUSIC_OVERWORLD = DIR_MUSIC + "overworld.mp3";
	public static final String SOUND_JUMP = DIR_SOUND + "jump.mp3";
	public static final String SOUND_COIN = DIR_SOUND + "coin.mp3";
	public static final String SOUND_COIN_BUMP = DIR_SOUND + "coin_bump.mp3";
	public static final String SOUND_BREAK_BLOCK = DIR_SOUND + "break_block.mp3";
	public static final String[] SOUNDS = { SOUND_JUMP, SOUND_COIN, SOUND_BREAK_BLOCK, SOUND_COIN_BUMP };
	public static final String[] MUSICS = { MUSIC_OVERWORLD };
	// ==========================
	private static final float ZOOM_FACTOR = 1f;
	private static final float VELOCITY_FACTOR = 1;
	// ==========================
	// ==========================

	/** create static bodies based on map layers */
	public static void createStaticBodies(World world, MapLayer ml) {
		if (isObjectLayer(ml)) {
			MapObjects mos = ml.getObjects();
			Array<RectangleMapObject> arr = mos.getByType(RectangleMapObject.class);
			for (MapObject mo : arr) {
				createStaticBody(world, mo);
			}
		}
	}

	public static Body createStaticBody(World world, MapObject mo) {
		RectangleMapObject rmo = (RectangleMapObject) mo;
		Rectangle r = rmo.getRectangle();
		// =========
		BodyDef bd = new BodyDef();
		bd.type = BodyType.StaticBody;
		bd.position.set(ppm(r.x + r.width / 2), ppm(r.y + r.height / 2));
		// =========
		PolygonShape shape = new PolygonShape();
		shape.setAsBox(ppm(r.getWidth() / 2), ppm(r.getHeight() / 2));
		FixtureDef fd = new FixtureDef();
		fd.filter.categoryBits = BodyBit.OBJECT.bit();
		fd.shape = shape;
		// =========
		Body body = world.createBody(bd);
		body.createFixture(fd);
		// =========
		return body;
	}

	public static boolean isObjectLayer(MapLayer ml) {
		return !(ml instanceof TiledMapTileLayer) && !(ml instanceof TiledMapImageLayer)
				&& !(ml instanceof MapGroupLayer);
	}

	public static float velocity(float n) {
		return n * VELOCITY_FACTOR;
	}

	public static int velocity(int n) {
		return (int) (n * VELOCITY_FACTOR);
	}

	public static float zoom(float n) {
		return n * ZOOM_FACTOR;
	}

	public static int zoom(int n) {
		return (int) (n * ZOOM_FACTOR);
	}

	public static float ppm(float f) {
		return f / 100;
	}

	public static Vector2 ppm(Vector2 v) {
		v.x = ppm(v.x);
		v.y = ppm(v.y);
		return v;
	}

	public static float mpp(float f) {
		return f * 100;
	}

//	public static int ppm(int f) {
//		return f / 100;
//	}
//	(30.0,344.0,0.0)
//	(0.3,2.4104,0.0)	

}
