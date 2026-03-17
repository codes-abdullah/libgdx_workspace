package codes.abdullah.gdx.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.assets.AssetManager;
import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.Body;
import com.badlogic.gdx.physics.box2d.BodyDef;
import com.badlogic.gdx.physics.box2d.BodyDef.BodyType;
import com.badlogic.gdx.physics.box2d.Box2DDebugRenderer;
import com.badlogic.gdx.physics.box2d.CircleShape;
import com.badlogic.gdx.physics.box2d.Fixture;
import com.badlogic.gdx.physics.box2d.FixtureDef;
import com.badlogic.gdx.physics.box2d.PolygonShape;
import com.badlogic.gdx.physics.box2d.World;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.utils.viewport.Viewport;

import codes.abdullah.gdx.MainGDX;
import codes.abdullah.gdx.UIInteractiveCharacterStateMarker;
import codes.abdullah.gdx.scenes.DebugHud;
import codes.abdullah.gdx.scenes.Hud;
import codes.abdullah.gdx.sprites.Mario;
import static codes.abdullah.gdx.Utils.*;

public class TestScreen implements PlayScreen {
	Texture image = new Texture("libgdx150.png");
	private OrthographicCamera cam;
	private Viewport viewport;
	MainGDX main;
	DebugHud hud;
	World world;
	Box2DDebugRenderer b2dr;
	Body ground, ch;
PlayMap map;
	public TestScreen(MainGDX main) {

		this.main = main;

	}

	@Override
	public void show() {
		this.cam = new OrthographicCamera();
		this.viewport = new FitViewport(ppm(MainGDX.VIEWPORT_WIDTH), ppm(MainGDX.VIEWPORT_HEIGHT), cam);
		this.viewport.apply();
		hud = new DebugHud(this);
map = new PlayMap(this);
		world = new World(new Vector2(0, -9.81f), true);
		b2dr = new Box2DDebugRenderer();

		PolygonShape shape = new PolygonShape();
		shape.set(new Vector2[] { //
				ppm(new Vector2(-500, -5)), // bottom-left
				ppm(new Vector2(-500, 5)), // top-left
				ppm(new Vector2(500, 5)), // top-right
				ppm(new Vector2(500, -5)) // bottom-right
		});

		FixtureDef fd = new FixtureDef();
		fd.shape = shape;

		BodyDef bd = new BodyDef();

		bd.type = BodyType.StaticBody;
		bd.position.set(0, 0);
		ground = world.createBody(bd);
		ground.createFixture(fd);

		CircleShape cr = new CircleShape();
		cr.setRadius(ppm(10));

		fd = new FixtureDef();
		fd.shape = cr;
		bd = new BodyDef();
		bd.type = BodyType.DynamicBody;
		bd.position.set(0, ppm(50));

		ch = world.createBody(bd);
		ch.createFixture(fd);

		hud.add("velocity");
	}

	@Override
	public void render(float delta) {
		SpriteBatch batch = main.batch;
		ScreenUtils.clear(0, 0, 0, 0); // Clear screen
		Vector2 pos = ch.getPosition();
		Vector2 lv = ch.getLinearVelocity();
map.render(delta);
		hud.set("velocity", String.format("%.2fx%.2f", lv.x, lv.y));

		world.step(1 / 60f, 6, 2);
		cam.update();

		hud.render(delta);
		main.batch.setProjectionMatrix(cam.combined);
		hud.stage.draw();
		b2dr.render(world, cam.combined);

		float y = Math.round(pos.y * 100f) / 100f;

		if (Gdx.input.isKeyPressed(Input.Keys.UP) && !state.isJumping()) {
			state.setY(UIInteractiveCharacterStateMarker.StateEnum.JUMP_ASC);
			ch.applyLinearImpulse(new Vector2(0, 4f), ch.getWorldCenter(), true);
		}
		
		

		if (Gdx.input.isKeyPressed(Input.Keys.RIGHT)) {
			Vector2 xx = new Vector2(ppm(50f), 0);
			if (lv.x < 1)
				ch.applyLinearImpulse(xx, ch.getWorldCenter(), true);
			else
				ch.setLinearVelocity(xx);
		}
		if (Gdx.input.isKeyPressed(Input.Keys.LEFT)) {
			Vector2 xx = new Vector2(ppm(-50f), 0);
			if (lv.x > -1)
				ch.applyLinearImpulse(xx, ch.getWorldCenter(), true);
			else
				ch.setLinearVelocity(xx);
		}
		
		
		cam.position.set(ch.getPosition(), 0);

	}
	
	UIInteractiveCharacterStateMarker state = new UIInteractiveCharacterStateMarker();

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
