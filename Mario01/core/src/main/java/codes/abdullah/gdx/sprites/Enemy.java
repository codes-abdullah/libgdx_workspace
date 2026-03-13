package codes.abdullah.gdx.sprites;

import static codes.abdullah.gdx.Utils.ppm;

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

import codes.abdullah.gdx.screens.PlayScreen;

public abstract class Enemy extends Sprite {

	public Body body;
	private PlayScreen ps;
	private float statetime;
	private Animation<TextureRegion> walkAnimation;
	private Array<TextureRegion> frames;
	
	public Enemy(PlayScreen ps, String textureName) {
		super(ps.getAtlas().findRegion(textureName));

		this.ps = ps;
		BodyDef bd = new BodyDef();
		bd.position.set(ppm(30), ppm(300));
		bd.type = BodyType.DynamicBody;

		CircleShape shape = new CircleShape();
		shape.setRadius(ppm(7));

		FixtureDef fd = new FixtureDef();
		fd.shape = shape;
		fd.filter.categoryBits = AbstractInteractiveObject.BIT_ENEMY;
		fd.filter.maskBits = AbstractInteractiveObject.BIT_GROUND | AbstractInteractiveObject.BIT_COIN | AbstractInteractiveObject.BIT_MARIO
				| AbstractInteractiveObject.BIT_BRICK | AbstractInteractiveObject.BIT_ENEMY | AbstractInteractiveObject.BIT_OBJECT;

		body = ps.getWorld().createBody(bd);
		body.createFixture(fd);

		EdgeShape head = new EdgeShape();
		head.set(new Vector2(ppm(-2), ppm(10)), new Vector2(ppm(2), ppm(10)));

		FixtureDef headfdef = new FixtureDef();
		headfdef.shape = head;
		headfdef.isSensor = true;

		body.createFixture(headfdef).setUserData(this);

	}


	@Override
	public void draw(Batch batch) {
		super.draw(batch);
	}



}
