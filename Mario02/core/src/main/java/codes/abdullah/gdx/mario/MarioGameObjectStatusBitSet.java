package codes.abdullah.gdx.mario;

import codes.abdullah.gdx.api.GameObjectBit;
import codes.abdullah.gdx.api.GameObjectBitRepository;
import codes.abdullah.gdx.api.GameObjectBitSet;

public class MarioGameObjectStatusBitSet extends MarioGameObjectContactBitSet {

	@Override
	public GameObjectBitRepository getRepository() {
		return MarioGameObjectStatusBitRepository.INSTANCE;
	}

	@Override
	public GameObjectBitSet newInstance(GameObjectBit... bits) {
		return new MarioGameObjectStatusBitSet(bits);
	}

	@Override
	public GameObjectBitSet newInstance(short bits) {
		return new MarioGameObjectStatusBitSet(bits);
	}

	public static GameObjectBitSet of(GameObjectBit... bb) {
		return new MarioGameObjectStatusBitSet(bb);
	}

	public static GameObjectBitSet of(int bits) {
		return new MarioGameObjectStatusBitSet((short) bits);
	}

	MarioGameObjectStatusBitSet(GameObjectBit... bb) {
		super(bb);
	}

	MarioGameObjectStatusBitSet(int bits) {
		super(bits);
	}

}
