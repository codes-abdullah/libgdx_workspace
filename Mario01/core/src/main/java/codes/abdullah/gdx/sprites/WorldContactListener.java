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

		int cbits = fa.getFilterData().categoryBits | fa.getFilterData().categoryBits;
		System.out.println(Integer.toBinaryString(cbits));
		switch (cbits) {
		case UIInteractiveObject.BIT_MARIO | UIInteractiveObject.BIT_COIN:
			System.out.println("conin hit");
			break;

		default:
			break;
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

}
