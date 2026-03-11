package codes.abdullah.gdx.sprites;

import com.badlogic.gdx.physics.box2d.Contact;
import com.badlogic.gdx.physics.box2d.ContactImpulse;
import com.badlogic.gdx.physics.box2d.ContactListener;
import com.badlogic.gdx.physics.box2d.Fixture;
import com.badlogic.gdx.physics.box2d.Manifold;

public class WorldContactListener implements ContactListener {

	private boolean handleNext = true;
	private InteractiveTileObject ito;
	private Mario mario;
	
	@Override
	public void beginContact(Contact contact) {
		if (!handleNext)
			return;
		handleNext = false;

		set(contact);
		if (ito != null) {
			ito.onHeadHit(mario);			
		}

	}

	@Override
	public void endContact(Contact contact) {
		handleNext = true;
		mario = null;
		ito = null;
	}

	@Override
	public void preSolve(Contact contact, Manifold oldManifold) {
		// TODO Auto-generated method stub

	}

	@Override
	public void postSolve(Contact contact, ContactImpulse impulse) {
		// TODO Auto-generated method stub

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
		
		if(head != null)
		mario = (Mario)head.getUserData();

		if (head != null && (other.getUserData() instanceof InteractiveTileObject)) {
			ito = (InteractiveTileObject) other.getUserData();			
		}
		
	}

}
