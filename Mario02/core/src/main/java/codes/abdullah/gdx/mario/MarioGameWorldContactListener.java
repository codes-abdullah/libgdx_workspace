package codes.abdullah.gdx.mario;

import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.Contact;
import com.badlogic.gdx.physics.box2d.ContactImpulse;
import com.badlogic.gdx.physics.box2d.ContactListener;
import com.badlogic.gdx.physics.box2d.Fixture;
import com.badlogic.gdx.physics.box2d.Manifold;
import com.badlogic.gdx.physics.box2d.WorldManifold;

import codes.abdullah.gdx.api.GameCharacter;
import codes.abdullah.gdx.api.GameObject;
import codes.abdullah.gdx.api.GameObjectBitSet;
import codes.abdullah.gdx.api.GameObjectPhysics;
import codes.abdullah.gdx.mario.character.Enemy;
import codes.abdullah.gdx.mario.character.Mario;
import codes.abdullah.gdx.mario.character.MarioPhysics;

public class MarioGameWorldContactListener implements ContactListener {

	private MarioGameWorld world;

	public MarioGameWorldContactListener(MarioGameWorld world) {
		this.world = world;
	}

	@Override
	public void beginContact(Contact contact) {
		Fixture fa = contact.getFixtureA();
		Fixture fb = contact.getFixtureB();
		GameObjectPhysics a = (GameObjectPhysics) fa.getUserData();
		GameObjectPhysics b = (GameObjectPhysics) fb.getUserData();

		GameObjectBitSet contactBit = MarioGameObjectContactBitSet
				.of(fa.getFilterData().categoryBits | fb.getFilterData().categoryBits);
		a.contact(contactBit);
		b.contact(contactBit);

		// ===========

		WorldManifold wm = contact.getWorldManifold();
		Vector2 normal = wm.getNormal();
		

		System.out.println("Normal: " + normal);

		if (normal.y > 0.5f) {
			System.out.println("b is above a, or a was hit from below");
		} else if (normal.y < -0.5f) {
			System.out.println("b is below a, or a was hit from above");
		} else if (normal.x > 0.5f) {
			System.out.println("b is to the right of a");
		} else if (normal.x < -0.5f) {
			System.out.println("b is to the left of a");
		}
	}

	@Override
	public void endContact(Contact contact) {
		Fixture fa = contact.getFixtureA();
		Fixture fb = contact.getFixtureB();
		GameObjectPhysics a = (GameObjectPhysics) fa.getUserData();
		GameObjectPhysics b = (GameObjectPhysics) fb.getUserData();

		GameObjectBitSet contactBit = MarioGameObjectContactBitSet
				.of(fa.getFilterData().categoryBits | fb.getFilterData().categoryBits);

		a.contact(a.getContactBit().xor(contactBit));
		b.contact(b.getContactBit().xor(contactBit));

	}

	@Override
	public void preSolve(Contact contact, Manifold oldManifold) {

	}

	@Override
	public void postSolve(Contact contact, ContactImpulse impulse) {

	}

	public MarioGameWorld getGameWorld() {
		return world;
	}

	private GameCharacter getCharacter(Object a, Object b) {
		return a instanceof GameCharacter ? (GameCharacter) a : (GameCharacter) b;
	}

	private MarioPhysics getMarioPhysics(GameObjectPhysics a, GameObjectPhysics b) {
		return a.getOwner() instanceof Mario ? (MarioPhysics) a : (MarioPhysics) b;
	}

	private Fixture getMarioFixture(Fixture a, Fixture b) {
		return a.getUserData() instanceof Mario ? a : b;
	}

	private Fixture getEnemyFixture(Fixture a, Fixture b) {
		return a.getUserData() instanceof Enemy ? a : b;
	}

	private Enemy getEnemy(GameCharacter a, GameCharacter b) {
		return a instanceof Enemy ? (Enemy) a : (Enemy) b;
	}

	private GameObject getCoinOrBrick(Object a, Object b) {
		return (a instanceof GameObject) || (a instanceof GameObject) ? (GameObject) a : (GameObject) b;
	}

}
