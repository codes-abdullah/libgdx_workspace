package codes.abdullah.gdx.api;

import com.badlogic.gdx.physics.box2d.Body;
import com.badlogic.gdx.physics.box2d.Fixture;

public interface GameObjectPhysics extends GameRender{

	GameObject getOwner();

	Body getBody();

	Fixture getFixture();

	GameObjectBitSet getCategoryBit();

	GameObjectBitSet getMaskBit();

	void transform(GameObjectBitSet bit);

	GameObjectBitSet getTransformationBit();

	GameObjectBitSet getStatusBit();

	void status(GameObjectBitSet bit);

}
