package codes.abdullah.gdx;

import codes.abdullah.gdx.sprites.BodyBits;

public interface UIInteractiveObject {

	boolean isDestroyed();

	BodyBits getBodyCategoryBits();

	default BodyBits getBodyMaskBits() {
		return getBodyCategoryBits().others();
	}

	void destroy();
}
