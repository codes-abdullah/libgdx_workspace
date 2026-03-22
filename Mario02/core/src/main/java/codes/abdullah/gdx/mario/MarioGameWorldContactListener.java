package codes.abdullah.gdx.mario;

import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.Contact;
import com.badlogic.gdx.physics.box2d.ContactImpulse;
import com.badlogic.gdx.physics.box2d.ContactListener;
import com.badlogic.gdx.physics.box2d.Fixture;
import com.badlogic.gdx.physics.box2d.Manifold;

import codes.abdullah.gdx.api.GameCharacter;
import codes.abdullah.gdx.api.GameCharacterPhysics;
import codes.abdullah.gdx.api.GameObject;
import codes.abdullah.gdx.api.GameObjectBitSet;
import codes.abdullah.gdx.mario.character.Enemy;
import codes.abdullah.gdx.mario.character.Mario;

public class MarioGameWorldContactListener implements ContactListener {

	private MarioGameWorld world;

	public MarioGameWorldContactListener(MarioGameWorld world) {
		this.world = world;
	}

	@Override
	public void beginContact(Contact contact) {
		Fixture fa = contact.getFixtureA();
		Fixture fb = contact.getFixtureB();
		Object a = fa.getUserData();
		Object b = fb.getUserData();

		GameObjectBitSet cbits = MarioGameObjectContactBitSet.of(fa.getFilterData().categoryBits | fb.getFilterData().categoryBits);
//		System.out.println(Enemy.ENEMY_AND_OBJECTS.is(cbits));
//		System.out.println(fa +"("+a+")"+ " vs "+fb+"("+b+")");
//		System.out.println("contact");
//		System.out.println("beginContact->" + cbits);
		if (MarioKeys.ENEMY_AND_OBJECT.is(cbits)) {
			//==============
			// Enemy vs Enemy
			//==============
			if (a instanceof Enemy && b instanceof Enemy) {
				Enemy ea = (Enemy) a;
				Enemy eb = (Enemy) b;
				GameObjectBitSet eat = ea.getPhysics().getTransformationBit().xor(MarioGameObjectTransformationBit.TRANSLATE_RIGHT, MarioGameObjectTransformationBit.TRANSLATE_LEFT);
				GameObjectBitSet ebt = ea.getPhysics().getTransformationBit().xor(MarioGameObjectTransformationBit.TRANSLATE_RIGHT, MarioGameObjectTransformationBit.TRANSLATE_LEFT);
				ea.getPhysics().transform(eat);
				eb.getPhysics().transform(ebt);
				return;
			}
			//==============
			// Enemy vs others (except Mario)
			//==============
			Enemy c = (Enemy) getCharacter(a, b);
			GameObjectBitSet eat = c.getPhysics().getTransformationBit().xor(MarioGameObjectTransformationBit.TRANSLATE_RIGHT, MarioGameObjectTransformationBit.TRANSLATE_LEFT);
			c.getPhysics().transform(eat);
		} else if (MarioKeys.MARIO_AND_ENEMY.is(cbits)) {
//			Fixture ef = getEnemyFixture(fa, fb);
//			Fixture mf = getMarioFixture(fa, fb);
//			Mario m = getMario(a, b);
//			Enemy e = getEnemy(a, b);
//			if (m.getBodyBox().getBodyFixture().equals(mf) && e.getBodyBox().getHeadFixture().equals(ef)) {
//				//==============
//				//Mario killing Enemy
//				//==============
//				e.destroy();
//			} else {
//				m.destroy();
//			}
		}else if (MarioKeys.MARIO_AND_COIN_OR_BRICK.is(cbits)) {
//			Fixture mf = getMarioFixture(fa, fb);
//			Fixture of = getEnemyFixture(fa, fb);
//			Mario m = getMario(a, b);
//			UIInteractiveObject e = getCoinOrBrick(a, b);
//			if (m.getBodyBox().getHeadFixture().equals(mf)) {
//				e.destroy();
//			}
		}else if(MarioKeys.MARIO_AND_GROUND.is(cbits)) {
			Fixture mf = getMarioFixture(fa, fb);
			Fixture of = getEnemyFixture(fa, fb);
			Mario m = getMario(a, b);
			m.getPhysics().status(MarioGameObjectStatusBitSet.of(MarioGameObjectStatusBit.GROUNDED));
		}
	}

	@Override
	public void endContact(Contact contact) {
		Fixture fa = contact.getFixtureA();
		Fixture fb = contact.getFixtureB();
		Object a = fa.getUserData();
		Object b = fb.getUserData();
		GameObjectBitSet cbits = MarioGameObjectContactBitSet.of(fa.getFilterData().categoryBits | fb.getFilterData().categoryBits);
//		System.out.println("endContact->" + cbits);
		if (MarioKeys.ENEMY_AND_OBJECT.is(cbits)) {
			
		} else if (MarioKeys.MARIO_AND_ENEMY.is(cbits)) {

		}else if (MarioKeys.MARIO_AND_COIN_OR_BRICK.is(cbits)) {

		}else if(MarioKeys.MARIO_AND_GROUND.is(cbits)) {
			Fixture mf = getMarioFixture(fa, fb);
			Fixture of = getEnemyFixture(fa, fb);
			Mario m = getMario(a, b);
			GameCharacterPhysics physics =  m.getPhysics();
			Vector2 lv = physics.getBody().getLinearVelocity();
			GameObjectBitSet bit = MarioGameObjectStatusBitSet.of(lv.y > 0 ?  MarioGameObjectStatusBit.JUMPPING : MarioGameObjectStatusBit.FALLING);
			m.getPhysics().status(bit);
		}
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

	private Mario getMario(Object a, Object b) {
		return a instanceof Mario ? (Mario) a : (Mario) b;
	}

	private Fixture getMarioFixture(Fixture a, Fixture b) {
		return a.getUserData() instanceof Mario ? a : b;
	}

	private Fixture getEnemyFixture(Fixture a, Fixture b) {
		return a.getUserData() instanceof Enemy ? a : b;
	}

	private Enemy getEnemy(Object a, Object b) {
		return a instanceof Enemy ? (Enemy) a : (Enemy) b;
	}
	
	private GameObject getCoinOrBrick(Object a, Object b) {
		return (a instanceof GameObject) || (a instanceof GameObject) ? (GameObject) a : (GameObject) b;
	}

}
