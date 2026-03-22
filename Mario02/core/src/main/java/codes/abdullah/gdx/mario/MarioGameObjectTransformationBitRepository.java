package codes.abdullah.gdx.mario;

import codes.abdullah.gdx.api.GameObjectBit;
import codes.abdullah.gdx.api.GameObjectBitRepository;

public class MarioGameObjectTransformationBitRepository implements GameObjectBitRepository {
	public static final MarioGameObjectTransformationBitRepository INSTANCE = new MarioGameObjectTransformationBitRepository();

	private MarioGameObjectTransformationBitRepository() {

	}

	@Override
	public GameObjectBit[] getAll() {
		return MarioGameObjectTransformationBit.values();
	}

}
