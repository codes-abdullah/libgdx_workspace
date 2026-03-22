package codes.abdullah.gdx.api;

import com.badlogic.gdx.InputProcessor;

public interface GameInputProcessor extends InputProcessor {
	GameObjectBitSet toGameObjectBitSet();
}