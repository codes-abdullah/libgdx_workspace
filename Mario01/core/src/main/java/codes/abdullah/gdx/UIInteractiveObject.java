package codes.abdullah.gdx;

public interface UIInteractiveObject {
	public static final short BIT_GROUND = 1;
	public static final short BIT_MARIO = 2;
	public static final short BIT_BRICK = 4;
	public static final short BIT_COIN = 8;
	public static final short BIT_DESTROYED = 16;
	public static final short BIT_OBJECT = 32;
	public static final short BIT_ENEMY = 64;
	
	void onInteract(UIInteractiveObject o);
	boolean isDestroyed();
	void setCategoryFilter(short categoryBits);
	
}
