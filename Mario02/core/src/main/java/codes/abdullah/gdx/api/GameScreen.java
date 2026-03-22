package codes.abdullah.gdx.api;

import java.util.Properties;

import com.badlogic.gdx.InputMultiplexer;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.assets.AssetManager;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.math.Vector2;

public interface GameScreen extends Screen, GameDispose, GameDrawing, GameRender {

	GameCamera getGameCamera();

	float ppm(float n);

	Vector2 ppm(Vector2 n);

	float mpp(float n);

	GameWorld getGameWorld();
	
	AssetManager getAssetManager();

	Properties getResources();

	SpriteBatch getSpriteBatch();

	TextureAtlas getTextureAtlas();
	
	GameHud getGameHud();
	
	GameHud getGameHudDebug();
	
	
	InputMultiplexer getInputMultiplexer();
	
}
