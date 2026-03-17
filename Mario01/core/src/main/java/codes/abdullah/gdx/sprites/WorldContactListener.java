package codes.abdullah.gdx.sprites;

import java.lang.Thread.State;

import com.badlogic.gdx.physics.box2d.Contact;
import com.badlogic.gdx.physics.box2d.ContactImpulse;
import com.badlogic.gdx.physics.box2d.ContactListener;
import com.badlogic.gdx.physics.box2d.Fixture;
import com.badlogic.gdx.physics.box2d.Manifold;

import codes.abdullah.gdx.UIInteractiveCharacter;
import codes.abdullah.gdx.UIInteractiveObject;
import codes.abdullah.gdx.UIInteractiveCharacterStateMarker.StateEnum;

public class WorldContactListener implements ContactListener {

	private boolean handleNext = true;
	private UIInteractiveObject uii;
	private Mario mario;

	@Override
	public void beginContact(Contact contact) {
		Fixture fa = contact.getFixtureA();
		Fixture fb = contact.getFixtureB();
		Object a = fa.getUserData();
		Object b = fb.getUserData();

		int cbits = fa.getFilterData().categoryBits | fb.getFilterData().categoryBits;
//		System.out.println(Enemy.ENEMY_AND_OBJECTS.is(cbits));
//		System.out.println(fa +"("+a+")"+ " vs "+fb+"("+b+")");
//		System.out.println("contact");
//		System.out.println("->" + BodyBits.of(cbits));
		if (Enemy.ENEMY_AND_OBJECTS.is(cbits)) {
			//==============
			// Enemy vs Enemy
			//==============
			if (a instanceof Enemy && b instanceof Enemy) {
				Enemy x = (Enemy) a;
				Enemy y = (Enemy) b;
				x.reverseRun();
				y.reverseRun();
				return;
			}
			//==============
			// Enemy vs others (except Mario)
			//==============
			Enemy c = (Enemy) getCharacter(a, b);
			c.reverseRun();
		} else if (Enemy.ENEMY_AND_MARIO.is(cbits)) {
			Fixture ef = getEnemyFixture(fa, fb);
			Fixture mf = getMarioFixture(fa, fb);
			Mario m = getMario(a, b);
			Enemy e = getEnemy(a, b);
			if (m.getBodyBox().getBodyFixture().equals(mf) && e.getBodyBox().getHeadFixture().equals(ef)) {
				//==============
				//Mario killing Enemy
				//==============
				e.destroy();
			} else {
				m.destroy();
			}
		}else if (Mario.MARIO_AND_COIN_OR_BRICK.is(cbits)) {
			Fixture mf = getMarioFixture(fa, fb);
			Fixture of = getEnemyFixture(fa, fb);
			Mario m = getMario(a, b);
			UIInteractiveObject e = getCoinOrBrick(a, b);
			if (m.getBodyBox().getHeadFixture().equals(mf)) {
				e.destroy();
			}
		}else if(Mario.MARIO_AND_GROUND.is(cbits)) {
			Fixture mf = getMarioFixture(fa, fb);
			Fixture of = getEnemyFixture(fa, fb);
			Mario m = getMario(a, b);
			m.getPhysics().beginGroundContact();
		}

	}

	@Override
	public void endContact(Contact contact) {
		Fixture fa = contact.getFixtureA();
		Fixture fb = contact.getFixtureB();
		Object a = fa.getUserData();
		Object b = fb.getUserData();

		int cbits = fa.getFilterData().categoryBits | fb.getFilterData().categoryBits;

		if(Mario.MARIO_AND_GROUND.is(cbits)) {
			Mario m = getMario(a, b);
			m.getPhysics().endGroundContact();
		}
	}

	@Override
	public void preSolve(Contact contact, Manifold oldManifold) {

	}

	@Override
	public void postSolve(Contact contact, ContactImpulse impulse) {

	}

	private UIInteractiveCharacter getCharacter(Object a, Object b) {
		return a instanceof UIInteractiveCharacter ? (UIInteractiveCharacter) a : (UIInteractiveCharacter) b;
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
	
	private UIInteractiveObject getCoinOrBrick(Object a, Object b) {
		return (a instanceof Coin) || (a instanceof Brick) ? (UIInteractiveObject) a : (UIInteractiveObject) b;
	}
}
