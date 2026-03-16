package codes.abdullah.gdx.screens;

import com.badlogic.gdx.Screen;
import com.badlogic.gdx.assets.AssetManager;
import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.physics.box2d.Body;
import com.badlogic.gdx.physics.box2d.Fixture;
import com.badlogic.gdx.physics.box2d.World;
import com.badlogic.gdx.utils.viewport.Viewport;

import codes.abdullah.gdx.MainGDX;
import codes.abdullah.gdx.scenes.DebugHud;
import codes.abdullah.gdx.scenes.Hud;
import codes.abdullah.gdx.sprites.Mario;

public interface PlayScreen extends Screen {

	public MainGDX getMain();

	public World getWorld();

	public Mario getMario();

	public AssetManager getAssetManager();

	public Music getMusic() ;

	public Viewport getViewport();

	public TextureAtlas getAtlas() ;

	public OrthographicCamera getCamera();

	public PlayMap getMap();



	/**
	 * Queue to destroy bodies to be destroyed
	 */
	public void queueToDestroy(Body body);

	public void queueToDestroy(Fixture fixture);

	public Hud getHud();
	public DebugHud getDebugHud();

}
