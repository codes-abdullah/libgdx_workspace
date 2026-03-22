package codes.abdullah.gdx.mario;

import codes.abdullah.gdx.api.GameObjectBit;
import codes.abdullah.gdx.api.GameObjectBitRepository;

public enum MarioGameObjectContactBit implements GameObjectBit {

	GROUND(1), //
	MARIO(2), //
	BRICK(4), //
	COIN(8), //
	DESTROYED(16), //
	OBJECT(32), //
	ENEMY(64),
	PIPE(128);//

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
