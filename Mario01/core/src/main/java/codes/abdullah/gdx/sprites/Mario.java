package codes.abdullah.gdx.sprites;

import static codes.abdullah.gdx.Utils.ppm;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.audio.Sound;
import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.Body;
import com.badlogic.gdx.physics.box2d.BodyDef;
import com.badlogic.gdx.physics.box2d.BodyDef.BodyType;
import com.badlogic.gdx.physics.box2d.CircleShape;
import com.badlogic.gdx.physics.box2d.EdgeShape;
import com.badlogic.gdx.physics.box2d.FixtureDef;
import com.badlogic.gdx.utils.Array;

import codes.abdullah.gdx.MainGDX;
import codes.abdullah.gdx.Utils;
import codes.abdullah.gdx.screens.PlayScreen;

public class Mario extends Sprite {
	public enum State {
		STAND, RUN_RIGHT, RUN_LEFT, JUMP_ASC, JUMP_DEC, BREAK
	}

	private State currentYState, previousYState, currentXState, previousXState;
	private boolean runningRight;
	private float stateTimer;
	public Body body;
	private PlayScreen ps;
	private MainGDX main;
	public TextureRegion stand;
	public TextureRegion breaking;
	private Animation<TextureRegion> runAnimation;
	private Animation<TextureRegion> jumpAnimation;
	private float xImpulseFactor, xImpulse, xVelocityLimit;

	public Mario(PlayScreen ps, String textureName) {
		super(ps.getAtlas().findRegion(textureName));

		this.ps = ps;
		BodyDef bd = new BodyDef();
		bd.position.set(ppm(30), ppm(300));
		bd.type = BodyType.DynamicBody;

		CircleShape shape = new CircleShape();
		shape.setRadius(ppm(7));

		FixtureDef fd = new FixtureDef();
		fd.shape = shape;
		fd.filter.categoryBits = InteractiveTileObject.BIT_MARIO;
		fd.filter.maskBits = InteractiveTileObject.BIT_GROUND | InteractiveTileObject.BIT_COIN
				| InteractiveTileObject.BIT_BRICK | InteractiveTileObject.BIT_ENEMY | InteractiveTileObject.BIT_OBJECT;

		body = ps.world.createBody(bd);
		body.createFixture(fd);

		currentYState = State.STAND;
		previousYState = State.STAND;

		Array<TextureRegion> runframes = new Array<TextureRegion>();
		for (int i = 1; i < 4; i++) {
			runframes.add(new TextureRegion(getTexture(), i * 16, 0, 16, 16));
		}
		runAnimation = new Animation<TextureRegion>(0.1f, runframes);

		Array<TextureRegion> jumpframes = new Array<TextureRegion>();
		jumpframes.clear();
		for (int i = 5; i < 6; i++) {
			jumpframes.add(new TextureRegion(getTexture(), i * 16, 0, 16, 16));
		}
		jumpAnimation = new Animation<TextureRegion>(0.1f, jumpframes);

		stand = new TextureRegion(getTexture(), 0, 0, 16, 16);
		breaking = new TextureRegion(getTexture(), 4 * 16, 0, 16, 16);

		setBounds(0, 0, ppm(16), ppm(16));
		setRegion(stand);

		EdgeShape head = new EdgeShape();
		head.set(new Vector2(ppm(-2), ppm(10)), new Vector2(ppm(2), ppm(10)));

		FixtureDef headfdef = new FixtureDef();
		headfdef.shape = head;
		headfdef.isSensor = true;

		body.createFixture(headfdef).setUserData(this);

	}

	public TextureRegion getFrame(float delta) {
		TextureRegion reg;
		Vector2 lv = body.getLinearVelocity();

		if (isJumping()) {
			reg = jumpAnimation.getKeyFrame(stateTimer);
		} else if (isRunning()) {
			reg = runAnimation.getKeyFrame(stateTimer, true);
		} else if (isBreaking()) {
			reg = breaking;
		} else {
			reg = stand;
		}

		if ((lv.x < 0 || !runningRight) && !reg.isFlipX()) {
			reg.flip(true, false);
			runningRight = false;
		} else if ((lv.x > 0 || runningRight) && reg.isFlipX()) {
			reg.flip(true, false);
			runningRight = true;
		}

		stateTimer = currentYState == previousYState ? stateTimer + delta : 0;
		previousYState = currentYState;
		return reg;
	}

	public void update(float delta) {
		setPosition(body.getPosition().x - getWidth() / 2, body.getPosition().y - getHeight() / 2);
		setRegion(getFrame(delta));

	}

	public void handleInput(float delta) {

		Vector2 lv = body.getLinearVelocity();

		if (isRunning() && lv.x == 0)
			setXState(State.STAND);

		if (currentYState == State.JUMP_DEC && lv.y == 0)
			setYState(State.STAND);

		if (currentYState == State.JUMP_ASC && lv.y < 0)
			setYState(State.JUMP_DEC);

		// ==================
		// prevent opposite keys pressed together
		// ==================
		if (Gdx.input.isKeyPressed(Input.Keys.UP) && Gdx.input.isKeyPressed(Input.Keys.DOWN))
			return;
		else if (Gdx.input.isKeyPressed(Input.Keys.RIGHT) && Gdx.input.isKeyPressed(Input.Keys.LEFT))
			return;

		xImpulseFactor = Gdx.input.isKeyPressed(Input.Keys.CONTROL_RIGHT) ? 1.5f : 1;
		xVelocityLimit = 2 * xImpulseFactor;
		xImpulse = 10 * xImpulseFactor;

		if (!isJumping() && Gdx.input.isKeyJustPressed(Input.Keys.UP)) {
			ps.assetManager.get(Utils.SOUND_JUMP, Sound.class).play();
			setYState(State.JUMP_ASC);
			if (!ps.exceedmap) {
				// =====================
				// if mario has some y-linear-velocity that may cause double jump, stop him
				// =====================
				if (body.getPosition().y == 0 && lv.y == 0) {
					body.setLinearVelocity(lv);
				}
			}
			body.applyLinearImpulse(new Vector2(0, 4f), body.getWorldCenter(), true);
		}

		if ((currentXState == State.RUN_RIGHT || currentXState == State.BREAK)
				&& Gdx.input.isKeyPressed(Input.Keys.LEFT) && lv.x >= 0) {
			setXState(State.BREAK);
			body.applyLinearImpulse(new Vector2(ppm(-xImpulse), 0), body.getWorldCenter(), true);
		} else if ((currentXState == State.RUN_LEFT || currentXState == State.BREAK)
				&& Gdx.input.isKeyPressed(Input.Keys.RIGHT) && lv.x <= 0) {
			setXState(State.BREAK);
			body.applyLinearImpulse(new Vector2(ppm(xImpulse), 0), body.getWorldCenter(), true);
		} else if (Gdx.input.isKeyPressed(Input.Keys.RIGHT) && lv.x <= xVelocityLimit) {
			setXState(State.RUN_RIGHT);
			body.applyLinearImpulse(new Vector2(ppm(xImpulse), 0), body.getWorldCenter(), true);
		} else if (Gdx.input.isKeyPressed(Input.Keys.LEFT) && lv.x >= -xVelocityLimit) {
			setXState(State.RUN_LEFT);
			if (!ps.exceedmap) {
				// =====================
				// prevent applying linear-impulse for mario to go far left in map <---
				if (body.getPosition().x < ppm(5))
					return;
				// =====================
			}
			body.applyLinearImpulse(new Vector2(ppm(-xImpulse), 0), body.getWorldCenter(), true);
		} else if (lv.x == 0) {
			setXState(State.STAND);
		}

//		System.out.println(currentXState+" vs "+currentYState+" vs ");
//		if(isBreaking())
//		System.out.println("BREAK"); 

	}

	@Override
	public void draw(Batch batch) {
		super.draw(batch);
	}

	public void stopXVelocity() {
		Vector2 v = body.getLinearVelocity();
		v.x = 0f;
		body.setLinearVelocity(v);
	}

	public void setYState(State s) {
		previousYState = currentYState;
		currentYState = s;
	}

	public void setXState(State s) {
		previousXState = currentXState;
		currentXState = s;
	}

	private boolean isJumping() {
		return currentYState == State.JUMP_ASC || currentYState == State.JUMP_DEC;
	}

	private boolean isRunning() {
		return currentXState == State.RUN_RIGHT || currentXState == State.RUN_LEFT;
	}

	public boolean isLookingRight() {
		return currentXState == State.RUN_RIGHT;
	}

	public boolean isLookingLeft() {
		return currentXState == State.RUN_LEFT;
	}

	private boolean isBreaking() {
		if (isJumping())
			return false;
		return currentXState == State.BREAK;
	}

}
