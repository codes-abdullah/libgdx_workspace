package codes.abdullah.gdx.screens;

import static codes.abdullah.gdx.Utils.ppm;

import com.badlogic.gdx.Screen;
import com.badlogic.gdx.assets.AssetManager;
import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.physics.box2d.Body;
import com.badlogic.gdx.physics.box2d.Fixture;
import com.badlogic.gdx.physics.box2d.World;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.utils.viewport.Viewport;

import codes.abdullah.gdx.MainGDX;
import codes.abdullah.gdx.scenes.DebugHud;
import codes.abdullah.gdx.scenes.Hud;
import codes.abdullah.gdx.sprites.DeadMario;
import codes.abdullah.gdx.sprites.Mario;

public class TestScreen implements PlayScreen {
	Texture image = new Texture("libgdx150.png");
	private OrthographicCamera cam;
	private Viewport viewport;
	MainGDX main;
	DebugHud hud;

	public TestScreen(MainGDX main) {

		this.main = main;
	}

	@Override
	public void show() {
		this.cam = new OrthographicCamera();
		this.viewport = new FitViewport(400, 400, cam);
		this.viewport.apply();
//		hud = new DebugHud(this);
	}

	@Override
	public void render(float delta) {
		SpriteBatch batch = main.batch;

		ScreenUtils.clear(1, 0, 0, 0); // Clear screen
cam.update();

//		hud.render(delta);
		main.batch.setProjectionMatrix(cam.combined);
//		hud.stage.draw();
		main.batch.begin();
		main.batch.draw(image, x, y);
        main.batch.end();
	}
int x,y;
	@Override
	public DebugHud getDebugHud() {
		return hud;
	}
	
	
	@Override
	public void resize(int width, int height) {

viewport.update(width, height);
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
	public void hide() {
		// TODO Auto-generated method stub

	}

	@Override
	public void dispose() {
		// TODO Auto-generated method stub

	}

	@Override
	public MainGDX getMain() {
		// TODO Auto-generated method stub
		return main;
	}

	@Override
	public World getWorld() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Mario getMario() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public AssetManager getAssetManager() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Music getMusic() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Viewport getViewport() {
		// TODO Auto-generated method stub
		return viewport;
	}

	@Override
	public TextureAtlas getAtlas() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public OrthographicCamera getCamera() {
		// TODO Auto-generated method stub
		return cam;
	}

	@Override
	public PlayMap getMap() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void queueToDestroy(Body body) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void queueToDestroy(Fixture fixture) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public Hud getHud() {
		// TODO Auto-generated method stub
		return null;
	}

}
