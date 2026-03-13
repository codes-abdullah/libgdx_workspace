package codes.abdullah.gdx;

import static codes.abdullah.gdx.Utils.ppm;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.Body;
import com.badlogic.gdx.physics.box2d.BodyDef;
import com.badlogic.gdx.physics.box2d.BodyDef.BodyType;
import com.badlogic.gdx.physics.box2d.CircleShape;
import com.badlogic.gdx.physics.box2d.EdgeShape;
import com.badlogic.gdx.physics.box2d.FixtureDef;
import com.badlogic.gdx.utils.Array;

public class UIInteractiveCharacterBodyBox {
	private Body body;
//	private TextureRegion stand;
	private Animation<TextureRegion> breakingAnimation;
	private Animation<TextureRegion> runAnimation;
	private Animation<TextureRegion> jumpAnimation;
	private Animation<TextureRegion> standAnimation;
	private UIInteractiveCharacter owner;
	private boolean runningRight;

	public UIInteractiveCharacterBodyBox(UIInteractiveCharacter ch) {
		this.owner = ch;
		BodyDef bd = new BodyDef();
		bd.position.set(ppm(ch.getInitialPosition()));
		bd.type = BodyType.DynamicBody;

		CircleShape shape = new CircleShape();
		shape.setRadius(ppm(7));

		FixtureDef fd = new FixtureDef();
		fd.shape = shape;
		fd.filter.categoryBits = ch.getBodyCategoryBits();
		fd.filter.maskBits = ch.getBodyMaskBits();

		body = ch.getPlayScreen().getWorld().createBody(bd);
		body.createFixture(fd);

		runAnimation = new Animation<TextureRegion>(0.1f, getFramesByAtlasCoordinates(owner.getRunAtlasCoordinates()));
		jumpAnimation = new Animation<TextureRegion>(0.1f,
				getFramesByAtlasCoordinates(owner.getJumpAtlasCoordinates()));
		System.out.println("------>");
		breakingAnimation = new Animation<TextureRegion>(0.1f,
				getFramesByAtlasCoordinates(owner.getBreakingAtlasCoordinates()));
		standAnimation = new Animation<TextureRegion>(0.1f,
				getFramesByAtlasCoordinates(owner.getStandAtlasCoordinates()));

		EdgeShape head = new EdgeShape();
		head.set(new Vector2(ppm(-2), ppm(10)), new Vector2(ppm(2), ppm(10)));

		FixtureDef headfdef = new FixtureDef();
		headfdef.shape = head;
		headfdef.isSensor = true;

		// ================
		body.createFixture(headfdef).setUserData(owner);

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
			System.out.printf("%d: %dx%d->%d\n", i, width, height, index * width);
			arr.add(new TextureRegion(texture, index * width, 0, width, height));
			index++;
		}
		return arr;
	}

	public Body getBody() {
		return body;
	}

	public TextureRegion getFrame(float delta) {
		TextureRegion reg;
		Vector2 lv = body.getLinearVelocity();
		UIInteractiveCharacterStateMarker state = owner.getState();
		if (state.isJumping()) {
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
