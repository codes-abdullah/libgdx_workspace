package codes.abdullah.gdx.mario;

import java.util.LinkedList;
import java.util.Queue;

import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.Box2DDebugRenderer;
import com.badlogic.gdx.physics.box2d.World;

import codes.abdullah.gdx.api.GameMap;
import codes.abdullah.gdx.api.GameObjectPhysics;
import codes.abdullah.gdx.api.GameScreen;
import codes.abdullah.gdx.api.GameWorld;

public class MarioGameWorld implements GameWorld {
	private World world;
	private Queue<GameObjectPhysics> destructionQueue;
	private GameScreen screen;
	private Box2DDebugRenderer b2dr;
	private GameMap map;
	public MarioGameWorld(GameScreen screen) {
		this.screen = screen;
		this.destructionQueue = new LinkedList<>();
		// ================
		float gravity = (float) screen.getResources().get(MarioKeys.GRAVITY);
		this.world = new World(new Vector2(0, gravity), true);
		this.world.setContactListener(new MarioGameWorldContactListener(this));
		this.b2dr = new Box2DDebugRenderer();
		this.map = new MarioGameMap(this, screen.getResources().getProperty(MarioKeys.MAP01));
		
	}

	@Override
	public World getWorld() {
		return world;
	}

	@Override
	public void destroy(GameObjectPhysics p) {
		destructionQueue.offer(p);
	}

	@Override
	public GameScreen getScreen() {
		return screen;
	}

	@Override
	public void render(float delta) {
		world.step(1 / 60f, 6, 2);
		if (!destructionQueue.isEmpty()) {
			for (GameObjectPhysics b : destructionQueue) {
				world.destroyBody(b.getBody());
			}
			destructionQueue.clear();
		}
		map.render(delta);
		//debug
		b2dr.render(world, screen.getGameCamera().getCamera().combined);
	}
	
	@Override
	public void draw(Batch batch) {
		map.draw(batch);
	}
	
	@Override
	public void dispose() {
		world.dispose();
		b2dr.dispose();
		destructionQueue.clear();	
		map.dispose();
	}

	
	
	@Override
	public Box2DDebugRenderer getDebugRenderer() {
		return b2dr;
	}


	@Override
	public GameMap getGameMap() {
		return map;
	}

	@Override
	public void show() {
		this.map.setInitialPosition(screen.getGameCamera());
		this.map.show();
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
