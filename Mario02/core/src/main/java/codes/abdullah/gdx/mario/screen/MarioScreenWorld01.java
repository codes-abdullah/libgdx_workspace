package codes.abdullah.gdx.mario.screen;

import java.util.Properties;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.InputMultiplexer;
import com.badlogic.gdx.assets.AssetManager;
import com.badlogic.gdx.graphics.Camera;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.utils.viewport.Viewport;

import codes.abdullah.gdx.api.GameCamera;
import codes.abdullah.gdx.api.GameHud;
import codes.abdullah.gdx.api.GameScreen;
import codes.abdullah.gdx.api.GameWorld;
import codes.abdullah.gdx.mario.MarioGameCamera;
import codes.abdullah.gdx.mario.MarioGameHud;
import codes.abdullah.gdx.mario.MarioGameHudDebug;
import codes.abdullah.gdx.mario.MarioGameWorld;
import codes.abdullah.gdx.mario.MarioKeys;

public class MarioScreenWorld01 implements GameScreen {

	private final SpriteBatch batch;
	private GameCamera camera;
	private AssetManager assetManager;
	private GameWorld world;
	private TextureAtlas atlas;
	private Properties resources;
	private float ppm;

	private GameHud hud, hudDebug;
	private InputMultiplexer inputMultiplexer;

	public MarioScreenWorld01(SpriteBatch batch, AssetManager assetManager, TextureAtlas atlas, Properties resources) {
		this.batch = batch;
		this.resources = resources;
		this.atlas = atlas;
		this.assetManager = assetManager;
		// ==================
		this.inputMultiplexer = new InputMultiplexer();
		Gdx.input.setInputProcessor(inputMultiplexer);
		// ==================
		this.ppm = (float) resources.get(MarioKeys.PPM);
		//================
		float viewportWidth = ppm((float) getResources().get(MarioKeys.VIEWPORT_WIDTH));
		float viewportHeight = ppm((float) getResources().get(MarioKeys.VIEWPORT_HEIGHT));
		Viewport viewport = new FitViewport(viewportWidth, viewportHeight, new OrthographicCamera());
		this.camera = new MarioGameCamera(this, viewport);
		//==============
		this.world = new MarioGameWorld(this);

		this.hud = new MarioGameHud(this);
		this.hudDebug = new MarioGameHudDebug(this);
	}

	@Override
	public void render(float delta) {
		Gdx.gl.glClearColor(0.15f, 0.15f, 0.2f, 1f);
		Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);
		Camera cam = camera.getCamera();
		// =================
		assetManager.update();
		world.render(delta);
		camera.render(delta);
		// ================
//		hud.render(delta);
		hudDebug.render(delta);
		// ================
		draw(batch);
		// ================
		batch.setProjectionMatrix(cam.combined);

	}

	@Override
	public void draw(Batch batch) {
		Camera cam = camera.getCamera();
		batch.setProjectionMatrix(cam.combined);
//		batch.begin();
//		batch.end();
		// ============
//		hud.draw(batch);
		hudDebug.draw(batch);
	}

	@Override
	public void dispose() {
		assetManager.dispose();
		world.dispose();
	}

	@Override
	public void resize(int width, int height) {
		camera.resize(width, height);
	}

	@Override
	public void pause() {
		// TODO Auto-generated method stub

	}

	@Override
	public void resume() {
		// TODO Auto-generated method stub

	}

	@Override
	public void show() {
		world.show();
		hud.show();
		hudDebug.show();
	}

	@Override
	public void hide() {
		// TODO Auto-generated method stub

	}

	@Override
	public GameCamera getGameCamera() {
		return camera;
	}

	@Override
	public float ppm(float f) {
		return f / ppm;
	}

	@Override
	public Vector2 ppm(Vector2 v) {
		return new Vector2(ppm(v.x), ppm(v.y));
	}

	@Override
	public float mpp(float f) {
		return f * ppm;
	}

	@Override
	public GameWorld getGameWorld() {
		return world;
	}

	@Override
	public AssetManager getAssetManager() {
		return assetManager;
	}

	@Override
	public Properties getResources() {
		return resources;
	}

	@Override
	public SpriteBatch getSpriteBatch() {
		return batch;
	}

	@Override
	public TextureAtlas getTextureAtlas() {
		return atlas;
	}

	@Override
	public GameHud getGameHud() {
		return hud;
	}
	
	@Override
	public GameHud getGameHudDebug() {
		return hudDebug;
	}

	@Override
	public InputMultiplexer getInputMultiplexer() {
		return inputMultiplexer;
	}
}
