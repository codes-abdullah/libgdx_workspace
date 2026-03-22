package codes.abdullah.gdx;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

import codes.abdullah.gdx.screens.Screen01;
import codes.abdullah.gdx.screens.TestScreen;
import static codes.abdullah.gdx.Utils.*;
/**
 * {@link com.badlogic.gdx.ApplicationListener} implementation shared by all
 * platforms.
 */
public class MainGDX extends Game {
	public SpriteBatch batch;
	
//	public static final int VIEWPORT_WIDTH = zoom(400);
//	public static final int VIEWPORT_HEIGHT = zoom(208);
//	public static final int WINDOW_WIDTH = 1024;
//	public static final int WINDOW_HEIGHT = 800;
	
	

	public MainGDX() {
		
	}

	@Override
	public void create() {
		batch = new SpriteBatch();
		setScreen(new Screen01(this));
//		setScreen(new TestScreen(this));
//		setScreen(new DebugScreen());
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
