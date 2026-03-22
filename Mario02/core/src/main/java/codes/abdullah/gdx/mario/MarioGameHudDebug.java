package codes.abdullah.gdx.mario;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Camera;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Label.LabelStyle;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.utils.Align;
import com.badlogic.gdx.utils.viewport.FitViewport;

import codes.abdullah.gdx.api.GameHud;
import codes.abdullah.gdx.api.GameScreen;

public class MarioGameHudDebug implements GameHud {
	private MarioGameCamera hudCamera;
	public Stage stage;
	private Map<String, Supplier<String>> suppliers;
	private Map<String, Label> labels;
	private GameScreen screen;
	private Table table;

	public MarioGameHudDebug(GameScreen screen) {
		this.screen = screen;
		this.labels = new HashMap<>();
		this.suppliers = new HashMap<>();
		float viewportWidth = (float) screen.getResources().get(MarioKeys.VIEWPORT_WIDTH);
		float viewportHeight = (float) screen.getResources().get(MarioKeys.VIEWPORT_HEIGHT);
		this.hudCamera = new MarioGameCamera(screen,
				new FitViewport(viewportWidth, viewportHeight, new OrthographicCamera()));
		this.stage = new Stage(hudCamera.getViewport(), screen.getSpriteBatch());

		// =============
		table = new Table();
		table.align(Align.top | Align.left);
		table.setFillParent(true);
		stage.addActor(table);
		// ================
		
	}

	@Override
	public void render(float delta) {
		for (Map.Entry<String, Supplier<String>> e : suppliers.entrySet()) {
			Label l = labels.get(e.getKey());
			l.setText(e.getValue().get());
		}
		hudCamera.render(delta);
		stage.getCamera().update();
	}

	@Override
	public void draw(Batch batch) {
		Camera camera = stage.getCamera();
		batch.setProjectionMatrix(camera.combined);
		stage.draw();
	}

	@Override
	public void dispose() {
		stage.dispose();
	}

	@SuppressWarnings("unchecked")
	@Override
	public void add(String key, Object value) {
		Supplier<String> supplier = (Supplier<String>) value;
		Label lbl = new Label("fps", new LabelStyle(new BitmapFont(), Color.WHITE));
		lbl.setFontScale(0.6f);
		table.add(lbl).padLeft(10).left().row();
		// ================
		labels.put(key, lbl);
		suppliers.put(key, supplier);
	}

	@Override
	public void remove(String key) {

	}

	@Override
	public GameScreen getScreen() {
		return screen;
	}

	@Override
	public void show() {
		Supplier<String> fps = () -> "fps: " + String.valueOf(Gdx.graphics.getFramesPerSecond());
		add("fps", fps);
		
	}

	@Override
	public void hide() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void resume() {
		// TODO Auto-generated method stub
		
	}

}
