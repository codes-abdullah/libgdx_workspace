package codes.abdullah.gdx.screens;

import static codes.abdullah.gdx.Utils.ppm;

import java.util.LinkedList;
import java.util.Queue;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.assets.AssetManager;
import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.audio.Sound;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.maps.tiled.TiledMap;
import com.badlogic.gdx.maps.tiled.TmxMapLoader;
import com.badlogic.gdx.maps.tiled.renderers.OrthogonalTiledMapRenderer;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.physics.box2d.Body;
import com.badlogic.gdx.physics.box2d.Box2DDebugRenderer;
import com.badlogic.gdx.physics.box2d.Fixture;
import com.badlogic.gdx.physics.box2d.World;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.utils.viewport.Viewport;

import codes.abdullah.gdx.MainGDX;
import codes.abdullah.gdx.Utils;
import codes.abdullah.gdx.scenes.Hud;
import codes.abdullah.gdx.sprites.Brick;
import codes.abdullah.gdx.sprites.Coin;
import codes.abdullah.gdx.sprites.Goomba;
import codes.abdullah.gdx.sprites.Ground;
import codes.abdullah.gdx.sprites.InteractiveTileObject;
import codes.abdullah.gdx.sprites.Mario;
import codes.abdullah.gdx.sprites.Pipe;
import codes.abdullah.gdx.sprites.WorldContactListener;

public class PlayScreen implements Screen {

	private final Rectangle mapRect;
	private final MainGDX main;
	private OrthographicCamera cam;
	private Viewport viewport;
	public Hud hud;
	private TmxMapLoader mapLoader;
	public TiledMap map;
	private OrthogonalTiledMapRenderer renderer;
	public World world;
	private Box2DDebugRenderer b2dr;
	private Mario mario;
	private TextureAtlas atlas;
	public boolean exceedmap = false;
	private int logcounter = 0;
	private Queue<Body> bodyDestructionQueue = new LinkedList<Body>();
	private Queue<Fixture> fixtureDestructionQueue = new LinkedList<>();
	public AssetManager assetManager;
	private Music music;
	ShapeRenderer sr;

	public PlayScreen(MainGDX main) {
		this.main = main;
		this.atlas = new TextureAtlas("mario/character/mario_and_enemies/all.pack");
		this.cam = new OrthographicCamera();
		this.viewport = new FitViewport(ppm(MainGDX.VIEWPORT_WIDTH), ppm(MainGDX.VIEWPORT_HEIGHT), cam);
		this.viewport.apply();
		this.hud = new Hud(main.batch);
		this.mapLoader = new TmxMapLoader();
		this.map = mapLoader.load("mario/map/tmx/1-1.tmx");
		this.renderer = new OrthogonalTiledMapRenderer(map, ppm(1));
		int mapWidth = map.getProperties().get("width", Integer.class)
				* map.getProperties().get("tilewidth", Integer.class);
		int mapHeight = map.getProperties().get("height", Integer.class)
				* map.getProperties().get("tileheight", Integer.class);
		this.mapRect = new Rectangle(0, 0, ppm(mapWidth), ppm(mapHeight));
		centerCameraY();

		this.world = new World(new Vector2(0, -9.81f), true);
		this.world.setContactListener(new WorldContactListener());
		this.mario = new Mario(this, Utils.ATLAS_LITTLE_MARIO);

		this.b2dr = new Box2DDebugRenderer();

		@SuppressWarnings("unchecked")
		Class<InteractiveTileObject>[] interactiveTileObjects = new Class[] { Coin.class, Brick.class, Ground.class,
				Pipe.class };

		for (Class<InteractiveTileObject> cls : interactiveTileObjects) {
			InteractiveTileObject.getByClass(this, map, cls);
		}
		sr = new ShapeRenderer();
		this.assetManager = new AssetManager();
		
		for(String m : Utils.MUSICS) {
			this.assetManager.load(m, Music.class);			
		}
		
		for(String m : Utils.SOUNDS) {
			this.assetManager.load(m, Sound.class);			
		}
		this.assetManager.finishLoading();
		this.assetManager.get(Utils.MUSIC_OVERWORLD, Music.class).play();

	}

	public TextureAtlas getAtlas() {
		return atlas;
	}

	private void centerCameraY() {
		// =====================
		// to center the cam to map Y axis, the map Y-center is mapHeight /2, and the
		// Y-center of upper part is (mapHeight + (mapHeight /2)) / 2
		// =====================

		// =====================
		// why no ppm for the viewport.getWorldWidth()/2? because already did when
		// initial the viewport instance
		// =====================
		Vector3 v = new Vector3(viewport.getWorldWidth() / 2, (mapRect.height + (mapRect.height / 2)) / 2, 0);
		this.cam.position.set(v);

	}

	@Override
	public void show() {

	}

	public void update(float delta) {
		handleInput(delta);
		assetManager.update();
		mario.update(delta);
		world.step(1 / 60f, 6, 2);
		hud.update(delta);
		// ======================
		// destroy and clear all bodies after world.step()
		// ======================
		for (Body b : bodyDestructionQueue) {
			world.destroyBody(b);
		}
		bodyDestructionQueue.clear();

		// ======================
		// destroy and clear all fixtures after world.step()
		// ======================
//		for (Fixture fixture : fixtureDestructionQueue) {
//			fixture.getBody().destroyFixture(fixture);
//		}
//		fixtureDestructionQueue.clear();
		
		cam.update();
		renderer.setView(cam);

		if (!exceedmap) {
			// =====================
			// if mario has some x-linear-velocity that may take him far left, stop him
			// =====================
			Vector2 lv = mario.body.getLinearVelocity();
			if (mario.body.getPosition().x < ppm(5) && lv.x < 0) {
				lv.x = 0f;
				mario.body.setLinearVelocity(lv);
			}
		}

		if (!exceedmap) {
			// =====================
			// prevent camera to go behind the map <---
			// =====================
			if (mario.body.getPosition().x > viewport.getWorldWidth() / 2)
				cam.position.x = mario.body.getPosition().x;
		}

//		logmario();
	}

	// sprite(30.0x285.96353)[16.0x16.0], sprite-region(15360x19200)[7168x18176],
	// sprite-texture[512x64], body(30.0x285.68558), stand(15360x19200)[7168x18176]
	private void logmario() {
		String sprite = String.format("sprite(%sx%s)[%sx%s]", mario.getX(), mario.getY(), mario.getWidth(),
				mario.getHeight());
//		String spriteRegion = null;
		String spriteRegion = String.format("sprite-region(%sx%s)[%sx%s]", mario.getRegionX(), mario.getRegionY(),
				mario.getRegionWidth(), mario.getRegionHeight());

		Rectangle r = mario.getBoundingRectangle();
		String spriteBounds = String.format("sprite-bounds(%sx%s)[%sx%s]", r.x, r.y, r.width, r.height);

//		String spriteTexture = null;
		String spriteTexture = String.format("sprite-texture[%sx%s]", mario.getTexture().getWidth(),
				mario.getTexture().getHeight());
		String body = String.format("body(%sx%s)", mario.body.getPosition().x, mario.body.getPosition().y);
//		String stand = null;
		String stand = String.format("stand(%sx%s)[%sx%s]", mario.stand.getRegionX(), mario.stand.getRegionY(),
				mario.stand.getRegionWidth(), mario.stand.getRegionHeight());
//		log("%s, %s, %s, %s, %s, %s\n", sprite, spriteBounds, spriteRegion, spriteTexture, body, stand);

	}

	private boolean canLog() {
		if (logcounter++ > 20) {
			logcounter = 0;
			return true;
		}
		return false;
	}

	private void log(String format, Object... args) {
		if (canLog())
			System.out.printf(format, args);
	}

	public void handleInput(float delta) {
//		if (Gdx.input.isTouched()) {
//			cam.position.y -= cam.position.y * delta;
//		}

		mario.handleInput(delta);

	}

	@Override
	public void render(float delta) {
		update(delta);
		Gdx.gl.glClearColor(0.15f, 0.15f, 0.2f, 1f);
		Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

		renderer.render();
		b2dr.render(world, cam.combined);

//		TextureRegion reg = mario.stand;
//		sr.setProjectionMatrix(cam.combined);
//		sr.begin(ShapeType.Filled);
//		sr.setColor(Color.WHITE);
//		sr.rect(reg.getRegionX()-2, reg.getRegionY()-2, reg.getRegionWidth()+4, reg.getRegionHeight()+4);
//		sr.end();
//
//		
//		sr.setProjectionMatrix(cam.combined);
//		sr.begin(ShapeType.Filled);
//		sr.setColor(Color.BLUE);
//		sr.rect(mario.getX(), mario.getY(), mario.getWidth(), mario.getHeight());
//        sr.end();

		main.batch.setProjectionMatrix(hud.stage.getCamera().combined);
		hud.stage.draw();
		main.batch.setProjectionMatrix(cam.combined);
		main.batch.begin();
		mario.draw(main.batch);
		main.batch.end();

	}

	@Override
	public void resize(int width, int height) {
		this.viewport.update(width, height);
		centerCameraY();
	}

	@Override
	public void pause() {

	}

	@Override
	public void resume() {

	}

	@Override
	public void hide() {

	}

	@Override
	public void dispose() {
		world.dispose();
		hud.dispose();
		map.dispose();
		b2dr.dispose();
		renderer.dispose();
		assetManager.dispose();
	}

	/**
	 * Queue to destroy bodies to be destroyed
	 */
	public void queueToDestroy(Body body) {
		bodyDestructionQueue.offer(body);
	}

	public void queueToDestroy(Fixture fixture) {
		fixtureDestructionQueue.offer(fixture);
	}



}
