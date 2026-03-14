package codes.abdullah.gdx.sprites;

public enum BodyBit {


	
	
	GROUND(1), //
	MARIO(2), //
	BRICK(4), //
	COIN(8), //
	DESTROYED(16), //
	OBJECT(32), //
	ENEMY(64);//

	private final short bit;

	private BodyBit(int bit) {
		this.bit = (short) bit;
	}

	public short bit() {
		return bit;
	}


	public boolean is(int f) {
		return (f & bit) == bit;
	}
}