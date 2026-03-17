package codes.abdullah.gdx;

import static codes.abdullah.gdx.Utils.ppm;

import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.Body;
import com.badlogic.gdx.physics.box2d.BodyDef;
import com.badlogic.gdx.physics.box2d.BodyDef.BodyType;
import com.badlogic.gdx.physics.box2d.CircleShape;
import com.badlogic.gdx.physics.box2d.EdgeShape;
import com.badlogic.gdx.physics.box2d.Fixture;
import com.badlogic.gdx.physics.box2d.FixtureDef;
import com.badlogic.gdx.physics.box2d.PolygonShape;
import com.badlogic.gdx.utils.Array;

public class UIInteractiveCharacterBodyBox {
	private Body body;
	private Fixture headFixture, bodyFixture;
	private Animation<TextureRegion> breakingAnimation;
	private Animation<TextureRegion> runAnimation;
	private Animation<TextureRegion> dieAnimation;

	private Animation<TextureRegion> jumpAnimation;
	private Animation<TextureRegion> standAnimation;
	private UIInteractiveCharacter owner;
	private boolean runningRight;

	public UIInteractiveCharacterBodyBox(UIInteractiveCharacter ch) {
		this.owner = ch;
		BodyDef bd = new BodyDef();
		bd.position.set(ppm(ch.getInitialPosition()));
		bd.type = BodyType.DynamicBody;

		CircleShape bodyShape = new CircleShape();
		bodyShape.setRadius(ppm(7));

		FixtureDef bodyFixtureDef = new FixtureDef();
		bodyFixtureDef.shape = bodyShape;
		bodyFixtureDef.filter.categoryBits = ch.getBodyCategoryBits().bits();
		bodyFixtureDef.filter.maskBits = ch.getBodyMaskBits().bits();

		body = ch.getPlayScreen().getWorld().createBody(bd);
		bodyFixture = body.createFixture(bodyFixtureDef);
		bodyFixture.setUserData(owner);

		runAnimation = new Animation<TextureRegion>(ch.getRunFrameDuration(), getFramesByAtlasCoordinates(owner.getRunAtlasCoordinates()));
		jumpAnimation = new Animation<TextureRegion>(ch.getJumpFrameDuration(),
				getFramesByAtlasCoordinates(owner.getJumpAtlasCoordinates()));
		breakingAnimation = new Animation<TextureRegion>(ch.getBreakFrameDuration(),
				getFramesByAtlasCoordinates(owner.getBreakingAtlasCoordinates()));
		standAnimation = new Animation<TextureRegion>(ch.getStandFrameDuration(),
				getFramesByAtlasCoordinates(owner.getStandAtlasCoordinates()));
		dieAnimation = new Animation<TextureRegion>(ch.getDieFrameDuration(),
				getFramesByAtlasCoordinates(owner.getDestroyAtlasCoordinates()));


		// ================
		PolygonShape headShape = new PolygonShape();
		Vector2[] vertices = new Vector2[4];
		vertices[0] = ppm(new Vector2(-3, 10));
		vertices[1] = ppm(new Vector2(3, 10));
		vertices[2] = ppm(new Vector2(-3, 8));
		vertices[3] = ppm(new Vector2(3, 8));
		headShape.set(vertices);
		
		FixtureDef headFixtureDef = new FixtureDef();
		headFixtureDef.shape = headShape;
		headFixtureDef.restitution = 0.5f;
		headFixtureDef.filter.categoryBits = ch.getBodyCategoryBits().bits();
		headFixtureDef.filter.maskBits = ch.getBodyMaskBits().bits();
//		headFixtureDef.friction = 0f;

		headFixture = body.createFixture(headFixtureDef);
		headFixture.setUserData(owner);
		
	}

	public Array<TextureRegion> getFramesByAtlasCoordinates(UIInteractiveCharacterAtlasCoordinates atlasCoordinates) {
		Array<TextureRegion> arr = new Array<TextureRegion>();
		if (atlasCoordinates == null)
			return arr;
		int index = atlasCoordinates.getIndex();
		int count = atlasCoordinates.getCount();
		int width = atlasCoordinates.getWidth();
		int height = atlasCoordinates.getHeight();
		TextureRegion texture = owner.getPlayScreen().getAtlas().findRegion(atlasCoordinates.getName());
		for (int i = 0; i < count; i++) {
//			System.out.printf("%d: %dx%d->%d\n", i, width, height, index * width);
			arr.add(new TextureRegion(texture, index * width, 0, width, height));
			index++;
		}
		return arr;
	}
	
	public Fixture getHeadFixture() {
		return headFixture;
	}
	
	public Fixture getBodyFixture() {
		return bodyFixture;
	}

	public Body getBody() {
		return body;
	}

	public Animation<TextureRegion> getBreakingAnimation() {
		return breakingAnimation;
	}

	public Animation<TextureRegion> getRunAnimation() {
		return runAnimation;
	}

	public Animation<TextureRegion> getDieAnimation() {
		return dieAnimation;
	}


	public Animation<TextureRegion> getJumpAnimation() {
		return jumpAnimation;
	}


	public Animation<TextureRegion> getStandAnimation() {
		return standAnimation;
	}

	public void setStandAnimation(Animation<TextureRegion> standAnimation) {
		this.standAnimation = standAnimation;
	}

	public TextureRegion getFrame(float delta) {
		TextureRegion reg;
		Vector2 lv = body.getLinearVelocity();
		UIInteractiveCharacterStateMarker state = owner.getState();
		if (owner.isDestroyed()) {
			reg = dieAnimation.getKeyFrame(state.getTimer());
		}else if (state.isJumping()) {
			reg = jumpAnimation.getKeyFrame(state.getTimer());
		} else if (state.isRunning()) {
			reg = runAnimation.getKeyFrame(state.getTimer(), true);
		} else if (state.isBreaking()) {
			reg = breakingAnimation.getKeyFrame(state.getTimer());
		} else {
			reg = standAnimation.getKeyFrame(state.getTimer());
		}

		if ((lv.x < 0 || !runningRight) && !reg.isFlipX()) {
			reg.flip(true, false);
			runningRight = false;
		} else if ((lv.x > 0 || runningRight) && reg.isFlipX()) {
			reg.flip(true, false);
			runningRight = true;
		}

		state.update(delta);
		return reg;
	}
}
