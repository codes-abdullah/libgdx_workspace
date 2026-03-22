package codes.abdullah.gdx.mario;

import codes.abdullah.gdx.api.GameObjectBit;
import codes.abdullah.gdx.api.GameObjectBitRepository;

public class MarioGameObjectContactBitRepository implements GameObjectBitRepository {
	public static final MarioGameObjectContactBitRepository INSTANCE = new MarioGameObjectContactBitRepository();
	
	private MarioGameObjectContactBitRepository() {
		
	}

	@Override
	public GameObjectBit[] getAll() {
		return MarioGameObjectContactBit.values();
	}

	

}
