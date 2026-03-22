package codes.abdullah.gdx.mario;

import codes.abdullah.gdx.api.GameObjectBit;
import codes.abdullah.gdx.api.GameObjectBitRepository;
import codes.abdullah.gdx.api.GameObjectBitSet;

public class MarioGameObjectTransformationBitSet extends MarioGameObjectContactBitSet {

	@Override
	public GameObjectBitRepository getRepository() {
		return MarioGameObjectTransformationBitRepository.INSTANCE;
	}

	@Override
	public GameObjectBitSet newInstance(GameObjectBit... bits) {
		return new MarioGameObjectTransformationBitSet(bits);
	}

	@Override
	public GameObjectBitSet newInstance(short bits) {
		return new MarioGameObjectTransformationBitSet(bits);
	}

	public static GameObjectBitSet of(GameObjectBit... bb) {
		return new MarioGameObjectTransformationBitSet(bb);
	}

	public static GameObjectBitSet of(int bits) {
		return new MarioGameObjectTransformationBitSet((short) bits);
	}

	MarioGameObjectTransformationBitSet(GameObjectBit... bb) {
		super(bb);
	}

	MarioGameObjectTransformationBitSet(int bits) {
		super(bits);
	}

}
