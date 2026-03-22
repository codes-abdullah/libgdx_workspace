package codes.abdullah.gdx.mario;

import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.Body;
import com.badlogic.gdx.physics.box2d.BodyDef;
import com.badlogic.gdx.physics.box2d.BodyDef.BodyType;
import com.badlogic.gdx.physics.box2d.CircleShape;
import com.badlogic.gdx.physics.box2d.Fixture;
import com.badlogic.gdx.physics.box2d.FixtureDef;
import com.badlogic.gdx.physics.box2d.World;

import codes.abdullah.gdx.api.GameCharacter;
import codes.abdullah.gdx.api.GameCharacterPhysics;
import codes.abdullah.gdx.api.GameCharacterPhysicsForce;
import codes.abdullah.gdx.api.GameCharacterSpriteCoordinates;
import codes.abdullah.gdx.api.GameInputProcessor;
import codes.abdullah.gdx.api.GameObjectBitSet;
import codes.abdullah.gdx.api.GameScreen;

public class MarioGameCharacterPhysics implements GameCharacterPhysics {

	private GameCharacter owner;
	private GameObjectBitSet categoryBit, maskBit, transformationBit, statusBit, contactBit;
	private Body body;
	private Fixture fixture; 
	private GameCharacterPhysicsForce force;
	private GameInputProcessor inputProcessor;

	public MarioGameCharacterPhysics(GameCharacter owner, GameObjectBitSet categoryBit, GameObjectBitSet maskBit,
			GameCharacterPhysicsForce force) {
		this.owner = owner;
		this.categoryBit = categoryBit;
		this.maskBit = maskBit;
		this.force = force;
		GameScreen screen = owner.getGameMap().getGameWorld().getScreen();
		// =================
		this.inputProcessor = new MarioGameTransformationInputProcessor();
		screen.getInputMultiplexer().addProcessor(inputProcessor);
		// =================
		this.transformationBit = MarioGameObjectTransformationBitSet.of(MarioGameObjectTransformationBit.IDEAL);
		this.statusBit = MarioGameObjectStatusBitSet.of(MarioGameObjectStatusBit.FALLING);
		this.contactBit = MarioGameObjectContactBitSet.of(MarioGameObjectContactBit.NONE);
		//==================
		GameCharacterSpriteCoordinates coordinates = owner.getCoordinates();
		World world = owner.getGameMap().getGameWorld().getWorld();
		BodyDef bd = new BodyDef();
		bd.position.set(screen.ppm(coordinates.getInitialPosition()));
		bd.type = BodyType.DynamicBody;

		CircleShape bodyShape = new CircleShape();
		bodyShape.setRadius(screen.ppm(7));

		FixtureDef bodyFixtureDef = new FixtureDef();
		bodyFixtureDef.shape = bodyShape;
		bodyFixtureDef.filter.categoryBits = categoryBit.bits();
		bodyFixtureDef.filter.maskBits = maskBit.bits();
		bodyFixtureDef.friction = screen.ppm(0.1f);

		body = world.createBody(bd);
		fixture = body.createFixture(bodyFixtureDef);
		fixture.setUserData(this);



	}

	@Override
	public GameObjectBitSet getStatusBit() {
		return statusBit;
	}

	@Override
	public GameCharacter getOwner() {
		return owner;
	}

	@Override
	public Body getBody() {
		return body;
	}

	@Override
	public Fixture getFixture() {
		return fixture;
	}

	@Override
	public GameObjectBitSet getCategoryBit() {
		return categoryBit;
	}

	@Override
	public GameObjectBitSet getMaskBit() {
		return maskBit;
	}

	GameObjectBitSet psb, ptb;

	@Override
	public void render(float delta) {
		Vector2 lv = body.getLinearVelocity();
		if(statusBit.is(MarioGameObjectStatusBit.JUMPPING) && lv.y < 0)
			status(MarioGameObjectStatusBitSet.of(MarioGameObjectStatusBit.FALLING));
		transformationBit = inputProcessor.toGameObjectBitSet();
//		transformationBit = transformationBit.or(input);

//		System.out.println(input +" vs "+transformationBit);

		if (!transformationBit.equals(ptb)) {
			ptb = transformationBit;
//			if (!transformationBit.equals(MarioGameObjectTransformationBitSet.of(MarioGameObjectTransformationBit.IDEAL)))
//				System.out.println("transform: " + transformationBit);

		}

		if (!statusBit.equals(psb)) {
			psb = statusBit;
//			System.out.println("status: " + statusBit);
		}

		if (transformationBit.isAny(MarioGameObjectTransformationBit.TRANSLATE_LEFT,
				MarioGameObjectTransformationBit.TRANSLATE_RIGHT)) {
			int direction = transformationBit.is(MarioGameObjectTransformationBit.TRANSLATE_LEFT) ? -1 : 1;
			if (Math.abs(lv.x) < force.getGroundMaxVelocity())
				body.applyForceToCenter((force.getGroundAccelerationForce() * direction), 0f, true);

		}

		if (transformationBit.is(MarioGameObjectTransformationBit.TRANSLATE_UP)) {
			if (!statusBit.isAny(MarioGameObjectStatusBit.JUMPPING, MarioGameObjectStatusBit.FALLING))
				body.setLinearVelocity(lv.x, force.getAirAccelerationForce());

		}

//		previousTransformationBit = transformationBit;
//		transformationBit = MarioGameObjectTransformationBitSet.of(MarioGameObjectTransformationBit.IDEAL);

	}

	@Override
	public void transform(GameObjectBitSet bit) {
		transformationBit = bit;
	}

	@Override
	public GameCharacterPhysicsForce getPhysicsForce() {
		return force;
	}
	
	@Override
	public GameObjectBitSet getContactBit() {
		return contactBit;
	}

	@Override
	public GameObjectBitSet getTransformationBit() {
		return transformationBit;
	}

	@Override
	public void status(GameObjectBitSet bit) {
		this.statusBit = bit;
	}

	@Override
	public void contact(GameObjectBitSet bit) {
		contactBit = bit;
	}
}
