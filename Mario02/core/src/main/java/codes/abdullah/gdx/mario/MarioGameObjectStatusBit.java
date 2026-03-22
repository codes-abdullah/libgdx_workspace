package codes.abdullah.gdx.mario;

import codes.abdullah.gdx.api.GameObjectBit;
import codes.abdullah.gdx.api.GameObjectBitRepository;

public enum MarioGameObjectStatusBit implements GameObjectBit {
	/** ideal */
	STATIC(0), //
	/** X touching the ground */
	GROUNDED(1 << 0), //
	/** X did not apply any force to leave the ground and to be in air */
	SUSPENDED(1 << 1), //
	/** X applied his own force to leave the ground and to be in air */
	JUMPPING(1 << 2), //
	/** X setting on top of Y, while Y is not on ground */
	ELEVATED(1 << 3), //
	/**
	 * X was in status of {@link #ELEVATED} or {@link #JUMPPING} and now going down
	 */
	FALLING(1 << 4),//
	;

	private final short bit;

	MarioGameObjectStatusBit(int bit) {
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
		return MarioGameObjectStatusBitRepository.INSTANCE;
	}
}