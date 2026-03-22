package codes.abdullah.gdx.api;

public interface GameObjectBit {

	default boolean is(short flag) {
		short bit = bit();
		return (flag & bit) == bit;
	}

	String getName();
	
	GameObjectBitRepository getRepository();
	
	short bit();
}
