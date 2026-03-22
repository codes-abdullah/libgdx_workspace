 package codes.abdullah.gdx.screens;

import static codes.abdullah.gdx.Utils.ppm;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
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
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.Body;
import com.badlogic.gdx.physics.box2d.Box2DDebugRenderer;
import com.badlogic.gdx.physics.box2d.Fixture;
import com.badlogic.gdx.physics.box2d.World;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.utils.viewport.Viewport;

import codes.abdullah.gdx.MainGDX;
import codes.abdullah.gdx.UIInteractiveCharacter;
import codes.abdullah.gdx.Utils;
import codes.abdullah.gdx.scenes.DebugHud;
import codes.abdullah.gdx.scenes.Hud;
import codes.abdullah.gdx.sprites.AbstractInteractiveObject;
import codes.abdullah.gdx.sprites.Brick;
import codes.abdullah.gdx.sprites.Coin;
import codes.abdullah.gdx.sprites.Goomba;
import codes.abdullah.gdx.sprites.Ground;
import codes.abdullah.gdx.sprites.Mario;
import codes.abdullah.gdx.sprites.Pipe;
import codes.abdullah.gdx.sprites.WorldContactListener;

public class Screen01 implements PlayScreen {

	private final MainGDX main;
	private OrthographicCamera cam;
	private Viewport viewport;
	public Hud hud;
	private PlayMap map;
	private World world;
	private Box2DDebugRenderer b2dr;
	private Mario mario;
	private TextureAtlas atlas;
	private int logcounter = 0;
	private Queue<Body> bodyDestructionQueue = new LinkedList<Body>();
	private Queue<Fixture> fixtureDestructionQueue = new LinkedList<>();
	private AssetManager assetManager;
	private Music music;
	private ShapeRenderer sr;
	private List<UIInteractiveCharacter> enemies = new ArrayList<UIInteractiveCharacter>();
	DebugHud dhud;

	public Screen01(MainGDX main) {
		this.main = main;
		this.atlas = new TextureAtlas("mario/character/mario_and_enemies/all.pack");
		this.cam = new OrthographicCamera();
		this.viewport = new FitViewport(ppm(MainGDX.VIEWPORT_WIDTH), ppm(MainGDX.VIEWPORT_HEIGHT), cam);
		this.viewport.apply();
		this.hud = new Hud(main.batch);
		this.dhud = new DebugHud(this);
		this.map = new PlayMap(this);

		map.centerCameraY();

		this.world = new World(new Vector2(0, -9.81f), true);
		this.world.setContactListener(new WorldContactListener());
		this.mario = new Mario(this);

//		enemies.addAll(Goomba.getList(this));

		this.b2dr = new Box2DDebugRenderer();

		@SuppressWarnings("unchecked")
		Class<AbstractInteractiveObject>[] interactiveTileObjects = new Class[] { Coin.class, Brick.class, Ground.class,
				Pipe.class };

		for (Class<AbstractInteractiveObject> cls : interactiveTileObjects) {
			AbstractInteractiveObject.getByClass(this, map.tiledMap, cls);
		}
		sr = new ShapeRenderer();
		this.assetManager = new AssetManager();

		for (String m : Utils.MUSICS) {
			this.assetManager.load(m, Music.class);
		}

		for (String m : Utils.SOUNDS) {
			this.assetManager.load(m, Sound.class);
		}
		this.assetManager.finishLoading();
//		this.assetManager.get(Utils.MUSIC_OVERWORLD, Music.class).play();

	}

	public MainGDX getMain() {
		return main;
	}

	public World getWorld() {
		return world;
	}

	public Mario getMario() {
		return mario;
	}

	public AssetManager getAssetManager() {
		return assetManager;
	}
@Override
public DebugHud getDebugHud() {
	return dhud;
}
	public Music getMusic() {
		return music;
	}

	public Viewport getViewport() {
		return viewport;
	}

	public TextureAtlas getAtlas() {
		return atlas;
	}

	public OrthographicCamera getCamera() {
		return cam;
	}

	public PlayMap getMap() {
		return map;
	}

	@Override
	public void show() {

	}

	@Override
	public void render(float delta) {

		Gdx.gl.glClearColor(0.15f, 0.15f, 0.2f, 1f);
		Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);
		// ==============================

		assetManager.update();
		world.step(1 / 60f, 6, 2);
		hud.render(delta);

		// ======================
		// destroy and clear all bodies after world.step()
		// ======================
		for (Body b : bodyDestructionQueue) {
			world.destroyBody(b);
		}
		bodyDestructionQueue.clear();
		cam.update();

		// ==============================

		mario.render(delta);
		mario.follow(cam);
		for (UIInteractiveCharacter e : enemies) {
			e.render(delta);
		}

		map.render(delta);

		main.batch.setProjectionMatrix(hud.stage.getCamera().combined);
		hud.stage.draw();

		main.batch.setProjectionMatrix(dhud.stage.getCamera().combined);
		dhud.stage.draw();

		main.batch.setProjectionMatrix(cam.combined);
		main.batch.begin();
		mario.draw(main.batch);

		for (UIInteractiveCharacter e : enemies) {
			e.draw(main.batch);
		}

		main.batch.end();

		dhud.render(delta);
		b2dr.render(world, cam.combined);

	}

	@Override
	public Hud getHud() {
		return hud;
	}

	@Override
	public void resize(int width, int height) {
		this.viewport.update(width, height);
		map.centerCameraY();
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
		map.dispose();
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
