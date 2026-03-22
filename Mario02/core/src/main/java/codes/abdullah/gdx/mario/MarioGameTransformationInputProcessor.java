package codes.abdullah.gdx.mario;

import java.util.HashMap;
import java.util.Map;

import com.badlogic.gdx.Input;

import codes.abdullah.gdx.api.GameInputProcessor;
import codes.abdullah.gdx.api.GameObjectBit;
import codes.abdullah.gdx.api.GameObjectBitSet;

public class MarioGameTransformationInputProcessor implements GameInputProcessor {
	private GameObjectBitSet bit;
	private Map<Integer, GameObjectBit> map;
	private Map<Integer, GameObjectBit> reversed;

	public MarioGameTransformationInputProcessor() {
		bit = MarioGameObjectTransformationBitSet.of(MarioGameObjectTransformationBit.IDEAL);
		map = new HashMap<>();
		map.put(Input.Keys.LEFT, MarioGameObjectTransformationBit.TRANSLATE_LEFT);
		map.put(Input.Keys.RIGHT, MarioGameObjectTransformationBit.TRANSLATE_RIGHT);
		map.put(Input.Keys.UP, MarioGameObjectTransformationBit.TRANSLATE_UP);
		map.put(Input.Keys.DOWN, MarioGameObjectTransformationBit.TRANSLATE_DOWN);
		
		reversed = new HashMap<>();
		reversed.put(Input.Keys.LEFT, MarioGameObjectTransformationBit.TRANSLATE_RIGHT);
		reversed.put(Input.Keys.RIGHT, MarioGameObjectTransformationBit.TRANSLATE_LEFT);
		reversed.put(Input.Keys.UP, MarioGameObjectTransformationBit.TRANSLATE_DOWN);
		reversed.put(Input.Keys.DOWN, MarioGameObjectTransformationBit.TRANSLATE_UP);
	}

	@Override
	public boolean keyDown(int keycode) {
		if (!map.containsKey(keycode))
			return false;
		GameObjectBit b = map.get(keycode);
		GameObjectBit r = reversed.get(keycode);
		bit = bit.or(b).not(r);
//		System.out.println("d: "+bit);
		return true;
	}

	@Override
	public boolean keyUp(int keycode) {
		if (!map.containsKey(keycode))
			return false;
		GameObjectBit b = map.get(keycode);
		bit = bit.not(b);
//		System.out.println("^: "+bit);
		return true;
	}

	@Override
	public boolean keyTyped(char character) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean touchDown(int screenX, int screenY, int pointer, int button) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean touchUp(int screenX, int screenY, int pointer, int button) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean touchCancelled(int screenX, int screenY, int pointer, int button) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean touchDragged(int screenX, int screenY, int pointer) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean mouseMoved(int screenX, int screenY) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean scrolled(float amountX, float amountY) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public GameObjectBitSet toGameObjectBitSet() {
		return bit;
	}

}
