package codes.abdullah.gdx.sprites;

import com.badlogic.gdx.physics.box2d.Contact;
import com.badlogic.gdx.physics.box2d.ContactImpulse;
import com.badlogic.gdx.physics.box2d.ContactListener;
import com.badlogic.gdx.physics.box2d.Fixture;
import com.badlogic.gdx.physics.box2d.Manifold;

import codes.abdullah.gdx.UIInteractiveObject;

public class MarioContactListener implements ContactListener {

	private boolean handleNext = true;
	private UIInteractiveObject uii;
	private Mario mario;

	@Override
	public void beginContact(Contact contact) {
		if (!handleNext)
			return;
		handleNext = false;

		set(contact);
		if (uii != null) {
			uii.onInteract(mario);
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
		Fixture a = contact.getFixtureA();
		Fixture b = contact.getFixtureB();
		Object ao = a.getUserData();
		Object bo = b.getUserData();

		Fixture head = null;
		Fixture other = null;
		if (ao != null && ao instanceof Mario) {
			head = a;
			other = b;
		} else if (bo != null && bo instanceof Mario) {
			head = b;
			other = a;
		}

		if (head != null)
			mario = (Mario) head.getUserData();

		if (head != null && (other.getUserData() instanceof UIInteractiveObject)) {
			uii = (UIInteractiveObject) other.getUserData();
		}

	}

}
