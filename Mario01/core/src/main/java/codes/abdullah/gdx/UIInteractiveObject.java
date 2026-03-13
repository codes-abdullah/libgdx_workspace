package codes.abdullah.gdx;

public interface UIInteractiveObject {
	void onInteract(UIInteractiveObject o);
	boolean isDestroyed();
	void setCategoryFilter(short categoryBits);
	
}
