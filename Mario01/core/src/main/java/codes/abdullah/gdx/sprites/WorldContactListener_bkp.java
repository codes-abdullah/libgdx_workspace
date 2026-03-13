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

public class WorldContactListener_bkp implements ContactListener {

	private boolean handleNext = true;
	private UIInteractiveObject uii;
	private Mario mario;

	@Override
	public void beginContact(Contact contact) {
		System.out.println("somssss");
		if (!handleNext)
			return;
//		handleNext = false;

		set(contact);
		if (uii != null) {
//			uii.onInteract(mario);
		}

	}

	@Override
	public void endContact(Contact contact) {
		handleNext = true;
		mario = null;
		uii = null;
	}

	@Override
	public void preSolve(Contact contact, Manifold oldManifold) {

	}

	@Override
	public void postSolve(Contact contact, ContactImpulse impulse) {

	}

	private void set(Contact contact) {
		Fixture _a = contact.getFixtureA();
		Fixture _b = contact.getFixtureB();
		Object a = _a.getUserData();
		Object b = _b.getUserData();

		System.out.println("checking..."+a+", vs "+b);
		if ((a instanceof UIInteractiveCharacter && b instanceof UIInteractiveCharacter)
				&& (a instanceof Mario || b instanceof Mario)) {
			Mario m = getMario(a, b);
			System.out.println("kill mario");
		} else if ((a instanceof UIInteractiveCharacter && b instanceof UIInteractiveObject)
				|| a instanceof UIInteractiveObject && b instanceof UIInteractiveCharacter) {
//			UIInteractiveCharacter k = (UIInteractiveCharacter) a;
//			k.getState().setY(StateEnum.RUN_LEFT);
			System.out.println("moving to opposite dir");
		}

//		
//		Fixture head = null;
//		Fixture other = null;
//		if (ao != null && ao instanceof Mario) {
//			head = a;
//			other = b;
//		} else if (bo != null && bo instanceof Mario) {
//			head = b;
//			other = a;
//		}
//
//		if (head != null)
//			mario = (Mario) head.getUserData();
//
//		if (head != null && (other.getUserData() instanceof UIInteractiveObject)) {
//			uii = (UIInteractiveObject) other.getUserData();
//		}

	}

	private Mario getMario(Object a, Object b) {
		return a instanceof Mario ? (Mario) a : (Mario) b;
	}

}
