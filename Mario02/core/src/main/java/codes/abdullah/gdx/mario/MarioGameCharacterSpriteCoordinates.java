package codes.abdullah.gdx.mario;

import com.badlogic.gdx.math.Vector2;

import codes.abdullah.gdx.api.GameCharacterSpriteCoordinates;

public class MarioGameCharacterSpriteCoordinates implements GameCharacterSpriteCoordinates {
	private final String name;
	private final int width, height;
	private final int count, index;
	private final Vector2 initialPosition;

	public MarioGameCharacterSpriteCoordinates(String name, int index, int width, int height, int count,
			Vector2 initialPosition) {
		this.name = name;
		this.index = index;
		this.width = width;
		this.height = height;
		this.count = count;
		this.initialPosition = new Vector2(initialPosition);
	}

	@Override
	public Vector2 getInitialPosition() {
		return new Vector2(initialPosition);
	}

	public int getIndex() {
		return index;
	}

	public String getName() {
		return name;
	}

	public int getWidth() {
		return width;
	}

	public int getHeight() {
		return height;
	}

	public int getCount() {
		return count;
	}

}
