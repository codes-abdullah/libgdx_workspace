package codes.abdullah.gdx.mario;

import codes.abdullah.gdx.api.GameObjectBit;
import codes.abdullah.gdx.api.GameObjectBitRepository;

public enum MarioGameObjectContactBit implements GameObjectBit {

	NONE        (0), //

	GROUND      (1 << 0), //
	MARIO       (1 << 1), //
	BRICK       (1 << 2), //
	COIN        (1 << 3), //
	DESTROYED   (1 << 4), //
	OBJECT      (1 << 5), //
	ENEMY       (1 << 6), //
	PIPE        (1 << 7); //

	private final short bit;

	private MarioGameObjectContactBit(int bit) {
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
