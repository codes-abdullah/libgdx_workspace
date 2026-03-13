package codes.abdullah.gdx.scenes;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Label.LabelStyle;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.utils.Align;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.utils.viewport.Viewport;

import codes.abdullah.gdx.MainGDX;
import codes.abdullah.gdx.UIView;

public class Hud implements UIView{
	public Stage stage;
	private Viewport viewport;
	private int worldTimer, score;
	private float timeCount;

	private Label lblCountdown, lblScore, lblTime, lblLevel, lblWorld, lblMario;

	public Hud(SpriteBatch batch) {
		this.worldTimer = 300;
		this.viewport = new FitViewport(MainGDX.VIEWPORT_WIDTH, MainGDX.VIEWPORT_HEIGHT, new OrthographicCamera());
		this.stage = new Stage(viewport, batch);
		
		Table table = new Table();
		table.align(Align.top);
		table.setFillParent(true);
		
		lblCountdown = new Label(String.format("%03d", worldTimer), new LabelStyle(new BitmapFont(), Color.WHITE));
		lblScore = new Label(String.format("%06d", score), new LabelStyle(new BitmapFont(), Color.WHITE));
		lblTime= new Label("Time", new LabelStyle(new BitmapFont(), Color.WHITE));
		lblWorld= new Label("WORLD", new LabelStyle(new BitmapFont(), Color.WHITE));
		lblLevel= new Label("1-1", new LabelStyle(new BitmapFont(), Color.WHITE));
		lblMario= new Label("MARIO", new LabelStyle(new BitmapFont(), Color.WHITE));
		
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
	public void dispose() {
		stage.dispose();
		
	}


	
	public void addBrickScore() {
		this.score += 50;
	}

	public void addCoinScore() {
		this.score += 200;
	}

	@Override
	public void render(float delta) {
		timeCount += delta;
		if(timeCount >= 1) {
			worldTimer--;
			lblCountdown.setText(String.format("%03d", worldTimer));
			timeCount = 0;			
		}	
		lblScore.setText(String.format("%06d", score));
	}
}
