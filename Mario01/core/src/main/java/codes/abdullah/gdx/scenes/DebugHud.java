package codes.abdullah.gdx.scenes;

import static codes.abdullah.gdx.Utils.ppm;

import java.util.HashMap;
import java.util.Map;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.Camera;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.physics.box2d.Body;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Label.LabelStyle;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.utils.Align;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.utils.viewport.Viewport;

import codes.abdullah.gdx.MainGDX;
import codes.abdullah.gdx.UIView;
import codes.abdullah.gdx.screens.PlayScreen;

public class DebugHud implements UIView {
	public Stage stage;

	private ShapeRenderer shapeRenderer;
	private Label lblWorldXY, lblScreenXY, lblCamXY, lblOtherXY, lblFPS;
	PlayScreen ps;
	private Map<String, Label> labels = new HashMap<String, Label>();
	private Table table;
	public DebugHud(PlayScreen ps) {
		this.ps = ps;
		Viewport viewport = new FitViewport(MainGDX.VIEWPORT_WIDTH, MainGDX.VIEWPORT_HEIGHT, new OrthographicCamera());
		this.stage = new Stage(viewport, ps.getMain().batch);

		table = new Table();
		table.align(Align.bottom | Align.left);
		table.setFillParent(true);

		lblFPS = new Label("0x0", new LabelStyle(new BitmapFont(), Color.WHITE));
		lblWorldXY = new Label("0x0", new LabelStyle(new BitmapFont(), Color.WHITE));
		lblScreenXY = new Label("0x0", new LabelStyle(new BitmapFont(), Color.WHITE));
		lblCamXY = new Label("0x0", new LabelStyle(new BitmapFont(), Color.WHITE));
		lblOtherXY = new Label("0x0", new LabelStyle(new BitmapFont(), Color.WHITE));
		lblCamXY.setAlignment(Align.left);
		table.add(lblFPS).left().row();
		table.add(lblScreenXY).left().row();
		table.add(lblWorldXY).left().row();
		table.add(lblCamXY).left().row();
		table.add(lblOtherXY).left().row();

		Skin skin = new Skin();
		Pixmap pixmap = new Pixmap(1, 1, Pixmap.Format.RGBA8888);
		pixmap.setColor(1, 1, 1, 1);
		pixmap.fill();
		Texture texture = new Texture(pixmap);
		pixmap.dispose();
		skin.add("white", texture);
		table.setBackground(skin.newDrawable("white", 0, 0, 0, 0.4f));

		stage.addActor(table);
		shapeRenderer = new ShapeRenderer();
	}
	
	public void add(String title) {
		Label l = new Label(title+": 0", new LabelStyle(new BitmapFont(), Color.WHITE));;
		table.add(l).left().row();
		labels.put(title, l);
		
	}
	
	public void set(String key, Object text) {
		labels.get(key).setText(key+": "+text);
	}

	@Override
	public void dispose() {
		stage.dispose();

	}

	@Override
	public void render(float delta) {
		Camera cam = ps.getCamera();
		updateCamera(delta);
		updateLabel();
		// ============================

		// draw cross at world center of camera view
		shapeRenderer.setProjectionMatrix(cam.combined);
		shapeRenderer.begin(ShapeRenderer.ShapeType.Line);

		float cx = cam.position.x;
		float cy = cam.position.y;
		float size = 0.2f; // world units

		// horizontal line
		shapeRenderer.line(cx - size, cy, cx + size, cy);

		// vertical line
		shapeRenderer.line(cx, cy - size, cx, cy + size);

		shapeRenderer.end();
	}

	private void updateLabel() {
		Camera cam = ps.getCamera();
		lblFPS.setText(String.format("FPS: %d", Gdx.graphics.getFramesPerSecond()));

		lblScreenXY.setText(String.format("screen: %dx%d", Gdx.input.getX(), Gdx.input.getY()));
		Vector3 world = ps.getCamera().unproject(new Vector3(Gdx.input.getX(), Gdx.input.getY(), 0));
		lblWorldXY.setText(String.format("world: %.2fx%.2f", world.x, world.y));
		lblCamXY.setText(String.format("cam: %.2fx%.2f", cam.position.x, cam.position.y));
		//==============
		
	}
	
	public void updateOtherLabel(String text) {
		lblOtherXY.setText(text);
	}

	private void updateCamera(float delta) {
		Camera cam = ps.getCamera();
		cam.update();
		
		
		
		if (Gdx.input.isKeyPressed(Input.Keys.A)) {
			cam.position.x = cam.position.x - ppm(1 + delta);
		}
		if (Gdx.input.isKeyPressed(Input.Keys.D)) {
			cam.position.x = cam.position.x + ppm(1 + delta);
		}
		if (Gdx.input.isKeyPressed(Input.Keys.W)) {
			cam.position.y = cam.position.y + ppm(1 + delta);
		}
		if (Gdx.input.isKeyPressed(Input.Keys.S)) {
			cam.position.y = cam.position.y - ppm(1 - delta);
		}
		if (Gdx.input.isKeyPressed(Input.Keys.NUM_0)) {
			cam.position.set(0, 0, 0);
		}
	}

}
