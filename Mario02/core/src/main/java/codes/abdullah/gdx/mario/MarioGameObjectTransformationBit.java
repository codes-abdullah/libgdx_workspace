package codes.abdullah.gdx.mario;

import codes.abdullah.gdx.api.GameObjectBit;
import codes.abdullah.gdx.api.GameObjectBitRepository;

public enum MarioGameObjectTransformationBit implements GameObjectBit {

	// Default / no transformation
	IDEAL(0), //

	// Translation
	TRANSLATE_RIGHT(1 << 0), //
	TRANSLATE_LEFT(1 << 1), //
	TRANSLATE_UP(1 << 2), //
	TRANSLATE_DOWN(1 << 3), //

	// Scaling
	SCALE_UP(1 << 4), //
	SCALE_DOWN(1 << 5), //
	SCALE_X(1 << 6), //
	SCALE_Y(1 << 7), //

	// Rotation
	ROTATE_CLOCKWISE(1 << 8), //
	ROTATE_COUNTERCLOCKWISE(1 << 9);//

	private final short bit;

	MarioGameObjectTransformationBit(int bit) {
		this.bit = (short) bit;
	}

	@Override
	public short bit() {
		return bit;
	}

	@Override
	public String getName() {
		return name();
	}

	@Override
	public GameObjectBitRepository getRepository() {
		return MarioGameObjectContactBitRepository.INSTANCE;
	}
}