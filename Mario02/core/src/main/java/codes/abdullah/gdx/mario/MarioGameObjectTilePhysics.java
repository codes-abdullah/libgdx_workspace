package codes.abdullah.gdx.mario;

import com.badlogic.gdx.maps.MapGroupLayer;
import com.badlogic.gdx.maps.MapLayer;
import com.badlogic.gdx.maps.MapObject;
import com.badlogic.gdx.maps.MapObjects;
import com.badlogic.gdx.maps.objects.RectangleMapObject;
import com.badlogic.gdx.maps.tiled.TiledMapImageLayer;
import com.badlogic.gdx.maps.tiled.TiledMapTileLayer;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.physics.box2d.Body;
import com.badlogic.gdx.physics.box2d.BodyDef;
import com.badlogic.gdx.physics.box2d.BodyDef.BodyType;
import com.badlogic.gdx.physics.box2d.Filter;
import com.badlogic.gdx.physics.box2d.Fixture;
import com.badlogic.gdx.physics.box2d.FixtureDef;
import com.badlogic.gdx.physics.box2d.PolygonShape;
import com.badlogic.gdx.utils.Array;

import codes.abdullah.gdx.api.GameMapTile;
import codes.abdullah.gdx.api.GameMapTilePhysics;
import codes.abdullah.gdx.api.GameObject;
import codes.abdullah.gdx.api.GameObjectBitSet;
import codes.abdullah.gdx.api.GameScreen;

public class MarioGameObjectTilePhysics implements GameMapTilePhysics {

	private GameMapTile tile;
	private Body body;
	private Fixture fixture;
	private GameObjectBitSet categoryBit, maskBit, statusBit, transformationBit, contactBit;

	public MarioGameObjectTilePhysics(GameMapTile tile, MapObject mo, GameObjectBitSet categoryBit,
			GameObjectBitSet maskBit, GameObjectBitSet statusBit, GameObjectBitSet transformationBit) {
		this.tile = tile;
		this.categoryBit = categoryBit;
		this.maskBit = maskBit;
		this.transformationBit = transformationBit;
		this.body = createStaticBody(tile, mo);
		Array<Fixture> arr = body.getFixtureList();
		if (arr.size != 1)
			throw new IllegalStateException();
		this.fixture = arr.get(0);
		this.fixture.setUserData(this);

		Filter f = new Filter();
		f.categoryBits = categoryBit.bits();
		f.maskBits = maskBit.bits();
		fixture.setFilterData(f);
	}

	@Override
	public GameObject getOwner() {
		return tile;
	}

	@Override
	public GameMapTile getGameMapTile() {
		return tile;
	}

	@Override
	public GameObjectBitSet getCategoryBit() {
		return categoryBit;
	}

	@Override
	public GameObjectBitSet getMaskBit() {
		return maskBit;
	}

	@Override
	public Body getBody() {
		return body;
	}

	@Override
	public Fixture getFixture() {
		return fixture;
	}

	@Override
	public void render(float delta) {

	}

	/** create static bodies based on map layers */
	public static void createStaticBodies(GameMapTile tile, MapLayer ml) {
		if (isObjectLayer(ml)) {
			MapObjects mos = ml.getObjects();
			Array<RectangleMapObject> arr = mos.getByType(RectangleMapObject.class);
			for (MapObject mo : arr) {
				createStaticBody(tile, mo);
			}
		}
	}

	public static Body createStaticBody(GameMapTile tile, MapObject mo) {
		RectangleMapObject rmo = (RectangleMapObject) mo;
		Rectangle r = rmo.getRectangle();
		// =========
		GameScreen screen = tile.getGameMap().getGameWorld().getScreen();
		BodyDef bd = new BodyDef();
		bd.type = BodyType.StaticBody;
		bd.position.set(screen.ppm(r.x + r.width / 2), screen.ppm(r.y + r.height / 2));
		// =========
		PolygonShape shape = new PolygonShape();
		shape.setAsBox(screen.ppm(r.getWidth() / 2), screen.ppm(r.getHeight() / 2));
		FixtureDef fd = new FixtureDef();
		fd.filter.categoryBits = MarioGameObjectContactBit.OBJECT.bit();
		fd.shape = shape;
		// =========
		Body body = screen.getGameWorld().getWorld().createBody(bd);
		body.createFixture(fd);
		// =========
		return body;
	}

	public static boolean isObjectLayer(MapLayer ml) {
		return !(ml instanceof TiledMapTileLayer) && !(ml instanceof TiledMapImageLayer)
				&& !(ml instanceof MapGroupLayer);
	}

	@Override
	public void transform(GameObjectBitSet bit) {
		this.transformationBit = bit;
	}

	@Override
	public GameObjectBitSet getStatusBit() {
		return statusBit;
	}

	@Override
	public GameObjectBitSet getTransformationBit() {
		return transformationBit;
	}

	@Override
	public void status(GameObjectBitSet bit) {
		this.statusBit=bit;
	}

	@Override
	public void contact(GameObjectBitSet bit) {
		this.contactBit = bit;
	}

	@Override
	public GameObjectBitSet getContactBit() {
		return contactBit;
	}

}
