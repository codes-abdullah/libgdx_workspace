package codes.abdullah.gdx.mario;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.g2d.Sprite;

import codes.abdullah.gdx.api.GameCharacter;
import codes.abdullah.gdx.api.GameCharacterPhysics;
import codes.abdullah.gdx.api.GameCharacterSpriteCoordinates;
import codes.abdullah.gdx.api.GameMap;
import codes.abdullah.gdx.api.GameObjectBitSet;
import codes.abdullah.gdx.api.GameObjectPhysics;
import codes.abdullah.gdx.api.GameScreen;
import codes.abdullah.gdx.util.ImplementationRequiredException;

public class MarioGameCharacter implements GameCharacter {

	private GameCharacterSpriteCoordinates coordinates;
	private GameMap map;
	private Sprite sprite;
	private static final GameObjectBitSet TRANSLATE_RIGHT = MarioGameObjectTransformationBitSet
			.of(MarioGameObjectTransformationBit.TRANSLATE_RIGHT);
	private static final GameObjectBitSet TRANSLATE_LEFT = MarioGameObjectTransformationBitSet
			.of(MarioGameObjectTransformationBit.TRANSLATE_LEFT);
	private static final GameObjectBitSet TRANSLATE_UP = MarioGameObjectTransformationBitSet
			.of(MarioGameObjectTransformationBit.TRANSLATE_UP);
	private static final GameObjectBitSet IDEAL = MarioGameObjectTransformationBitSet
			.of(MarioGameObjectTransformationBit.IDEAL);
	private GameObjectBitSet pressed;

	public MarioGameCharacter(GameMap map, GameCharacterSpriteCoordinates coordinates) {
		this.coordinates = coordinates;
		this.map = map;
		GameScreen screen = map.getGameWorld().getScreen();
		this.sprite = new Sprite(screen.getTextureAtlas().findRegion(coordinates.getName()));
		this.sprite.setRegion(0, 0, screen.ppm(16), screen.ppm(16));
		this.pressed = MarioGameObjectTransformationBitSet.of(MarioGameObjectTransformationBit.IDEAL);
		// ===============
		
	}

	@Override
	public GameCharacterSpriteCoordinates getCoordinates() {
		return coordinates;
	}

	@Override
	public Sprite getSprite() {
		return sprite;
	}

	@Override
	public void destroy() {

	}

	@Override
	public void render(float delta) {
		GameObjectPhysics physics = getPhysics();
		// ==================
		// prevent opposite keys pressed together
		// ==================
		if (Gdx.input.isKeyPressed(Input.Keys.UP) && Gdx.input.isKeyPressed(Input.Keys.DOWN))
			return;
		else if (Gdx.input.isKeyPressed(Input.Keys.RIGHT) && Gdx.input.isKeyPressed(Input.Keys.LEFT))
			return;
		
		
//		boolean left = Gdx.input.isKey(Input.Keys.LEFT) || Gdx.input.isKeyPressed(Input.Keys.LEFT);
//		
//		pressed.xor(Gdx.input.isKeyPressed(Input.Keys.LEFT) ? MarioGameObjectTransformationBit.TRANSLATE_LEFT : 0);
//
//		if (Gdx.input.isKeyPressed(Input.Keys.LEFT)) {
//			physics.transform(TRANSLATE_LEFT);
//		} else if (Gdx.input.isKeyPressed(Input.Keys.RIGHT)) {
//			physics.transform(TRANSLATE_RIGHT);
//		}
//
//		if (Gdx.input.isKeyJustPressed(Input.Keys.UP)) {
//			physics.transform(TRANSLATE_UP);
//		}

		
		physics.render(delta);
	}

	@Override
	public void draw(Batch batch) {
		sprite.draw(batch);
	}

	@Override
	public void dispose() {

	}

	@Override
	public GameMap getGameMap() {
		return map;
	}

	@Override
	public GameCharacterPhysics getPhysics() {
		throw new ImplementationRequiredException();
	}

	@Override
	public boolean isDestroyed() {
		return getPhysics().getCategoryBit().is(MarioGameObjectContactBit.DESTROYED);
	}

	@Override
	public void show() {
			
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
