package codes.abdullah.gdx.mario;

import codes.abdullah.gdx.api.GameObjectBit;
import codes.abdullah.gdx.api.GameObjectBitRepository;

public class MarioGameObjectStatusBitRepository implements GameObjectBitRepository {
	public static final MarioGameObjectStatusBitRepository INSTANCE = new MarioGameObjectStatusBitRepository();

	private MarioGameObjectStatusBitRepository() {

	}

	@Override
	public GameObjectBit[] getAll() {
		return MarioGameObjectStatusBit.values();
	}

}
