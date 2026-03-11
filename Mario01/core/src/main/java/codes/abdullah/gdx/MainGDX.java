package codes.abdullah.gdx;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.maps.MapGroupLayer;
import com.badlogic.gdx.maps.MapLayer;
import com.badlogic.gdx.maps.tiled.TiledMapImageLayer;
import com.badlogic.gdx.maps.tiled.TiledMapTileLayer;

import codes.abdullah.gdx.screens.PlayScreen;
import codes.abdullah.gdx.screens.TestScreen;

/**
 * {@link com.badlogic.gdx.ApplicationListener} implementation shared by all
 * platforms.
 */
public class MainGDX extends Game {
	public SpriteBatch batch;
	public static final int j = 1;
	public static final int VIEWPORT_WIDTH = 400*j;
	public static final int VIEWPORT_HEIGHT = 208*j;
	public static final int WINDOW_WIDTH = 600;
	public static final int WINDOW_HEIGHT = 400;

	public MainGDX() {
		
	}

	@Override
	public void create() {
		batch = new SpriteBatch();
		setScreen(new PlayScreen(this));
//		setScreen(new TestScreen(this));
	}

	@Override
	public void resize(int width, int height) {
		super.resize(width, height);
	}

	@Override
	public void render() {
		super.render();

	}

	@Override
	public void dispose() {
		super.dispose();
		batch.dispose();
	}



}
