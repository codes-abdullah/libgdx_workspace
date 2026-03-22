package codes.abdullah.gdx.mario;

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

public class MarioGameHud implements GameHud {
	private MarioGameCamera hudCamera;
	public Stage stage;
	private int worldTimer, score;
	private float timeCount;
	private Label lblCountdown, lblScore, lblTime, lblLevel, lblWorld, lblMario;
	private GameScreen screen;

	public MarioGameHud(GameScreen screen) {
		this.screen = screen;
		this.worldTimer = 300;
		float viewportWidth = (float) screen.getResources().get(MarioKeys.VIEWPORT_WIDTH);
		float viewportHeight = (float) screen.getResources().get(MarioKeys.VIEWPORT_HEIGHT);		
		this.hudCamera = new MarioGameCamera(screen, new FitViewport(viewportWidth, viewportHeight, new OrthographicCamera()));
		this.stage = new Stage(hudCamera.getViewport(), screen.getSpriteBatch());

		Table table = new Table();
		table.align(Align.top);
		table.setFillParent(true);

		lblCountdown = new Label(String.format("%03d", worldTimer), new LabelStyle(new BitmapFont(), Color.WHITE));
		lblScore = new Label(String.format("%06d", score), new LabelStyle(new BitmapFont(), Color.WHITE));
		lblTime = new Label("Time", new LabelStyle(new BitmapFont(), Color.WHITE));
		lblWorld = new Label("WORLD", new LabelStyle(new BitmapFont(), Color.WHITE));
		lblLevel = new Label("1-1", new LabelStyle(new BitmapFont(), Color.WHITE));
		lblMario = new Label("MARIO", new LabelStyle(new BitmapFont(), Color.WHITE));

		float pad = 10f;
		table.add(lblMario).expandX().padTop(pad);
		table.add(lblWorld).expandX().padTop(pad);
		table.add(lblTime).expandX().padTop(pad);
		table.row();
		table.add(lblScore).expandX();
		table.add(lblLevel).expandX();
		table.add(lblCountdown).expandX();

		stage.addActor(table);
	}

	@Override
	public void render(float delta) {
		timeCount += delta;
		if (timeCount >= 1) {
			worldTimer--;
			lblCountdown.setText(String.format("%03d", worldTimer));
			timeCount = 0;
		}
		lblScore.setText(String.format("%06d", score));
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

	@Override
	public void add(String key, Object value) {
		float v = (float) value;
		this.score += v;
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
		// TODO Auto-generated method stub
		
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
