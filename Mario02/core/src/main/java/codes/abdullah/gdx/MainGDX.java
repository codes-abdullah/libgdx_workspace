package codes.abdullah.gdx;

import java.util.Properties;
import java.util.ResourceBundle;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.assets.AssetManager;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;

import codes.abdullah.gdx.mario.MarioKeys;
import codes.abdullah.gdx.mario.screen.MarioScreenWorld01;

/**
 * {@link com.badlogic.gdx.ApplicationListener} implementation shared by all
 * platforms.
 */
public class MainGDX extends Game {
	private SpriteBatch batch;
	private TextureAtlas atlas;
	private AssetManager assetManager;
	public static final Properties resources = loadResources();

	@Override
	public void create() {
		batch = new SpriteBatch();
		assetManager = new AssetManager();
		atlas = new TextureAtlas(resources.getProperty(MarioKeys.ATLAS_ALL));
		setScreen(new MarioScreenWorld01(batch, assetManager, atlas, resources));
	}

	private static Properties loadResources() {
		ResourceBundle rb = ResourceBundle.getBundle("strings");
		Properties p = new Properties();
		for (String key : rb.keySet()) {
			p.put(key, parsePrimitive(rb.getString(key)));
		}
		return p;
	}

	public static Object parsePrimitive(Object obj) {
		if (obj == null)
			return null;

		String s = obj.toString().trim();

		// boolean
		if (s.equalsIgnoreCase("true") || s.equalsIgnoreCase("false")) {
			return Boolean.parseBoolean(s);
		}

		// char
		if (s.length() == 1) {
			return s.charAt(0);
		}

//		// byte
//		try {
//			return Byte.parseByte(s);
//		} catch (Exception ignored) {
//		}
//
//		// short
//		try {
//			return Short.parseShort(s);
//		} catch (Exception ignored) {
//		}

		// int
		try {
			return Integer.parseInt(s);
		} catch (Exception ignored) {
		}

		// long
		try {
			return Long.parseLong(s);
		} catch (Exception ignored) {
		}

		// float
		try {
			return Float.parseFloat(s);
		} catch (Exception ignored) {
		}

//		// double
//		try {
//			return Double.parseDouble(s);
//		} catch (Exception ignored) {
//		}

		// fallback → return original string
		return s;
	}

}
