package codes.abdullah.gdx.sprites;

import static codes.abdullah.gdx.Utils.velocity;

import java.util.ArrayList;
import java.util.List;

import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.Filter;

import codes.abdullah.gdx.UIInteractiveCharacterAtlasCoordinates;
import codes.abdullah.gdx.UIInteractiveCharacterStateMarker.StateEnum;
import codes.abdullah.gdx.Utils;
import codes.abdullah.gdx.screens.PlayScreen;

public class Goomba extends Enemy {
	private static final int GOOMBA_LINEAR_VELOCITY = velocity(30);
	private static final UIInteractiveCharacterAtlasCoordinates GOOMBA_RUN = new UIInteractiveCharacterAtlasCoordinates(
			Utils.ATLAS_GOOMBA, 0, 16, 16, 2);
	private static final UIInteractiveCharacterAtlasCoordinates GOOMBA_DESTROIED = new UIInteractiveCharacterAtlasCoordinates(
			Utils.ATLAS_GOOMBA, 2, 16, 16, 1);

	public Goomba(PlayScreen ps, Vector2 initialPosition) {
		super(ps, Utils.ATLAS_GOOMBA, initialPosition);
	}

	@Override
	public BodyBits getBodyCategoryBits() {
		return BodyBits.of(BodyBit.ENEMY);
	}

	@Override
	public UIInteractiveCharacterAtlasCoordinates getRunAtlasCoordinates() {
		return GOOMBA_RUN;
	}

	@Override
	public UIInteractiveCharacterAtlasCoordinates getJumpAtlasCoordinates() {
		return null;
	}

	@Override
	public UIInteractiveCharacterAtlasCoordinates getStandAtlasCoordinates() {
		return GOOMBA_RUN;
	}
	
	@Override
	public UIInteractiveCharacterAtlasCoordinates getDestroyAtlasCoordinates() {
		return GOOMBA_DESTROIED;
	}

	@Override
	public UIInteractiveCharacterAtlasCoordinates getBreakingAtlasCoordinates() {
		// TODO Auto-generated method stub
		return null;
	}
	

	
	@Override
	public float getVelocity() {
		return GOOMBA_LINEAR_VELOCITY;
	}

	public static List<Goomba> getList(PlayScreen ps) {
		List<Goomba> l = new ArrayList<Goomba>();
//		Vector2[] vv = new Vector2[20];
//		int k = 0;
//		for (int i = 0; i < vv.length; i++) {
//			vv[i] = v(50+k);
//			k += 20;
//		}
		Vector2[] vv = new Vector2[]{v(50), v(80)};
		for (Vector2 v : vv) {
			l.add(new Goomba(ps, v));
		}
		return l;
	}
	
	private static Vector2 v(int x) {
		return new Vector2(x, 300);
	}
}
