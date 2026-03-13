package codes.abdullah.gdx.sprites;

import static codes.abdullah.gdx.Utils.ppm;

import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.math.Vector2;

import codes.abdullah.gdx.UIInteractiveCharacter;
import codes.abdullah.gdx.UIInteractiveCharacterBodyBox;
import codes.abdullah.gdx.UIInteractiveCharacterStateMarker;
import codes.abdullah.gdx.UIInteractiveCharacterStateMarker.StateEnum;
import codes.abdullah.gdx.UIInteractiveObject;
import codes.abdullah.gdx.screens.PlayScreen;

public abstract class AbstractCharacter extends Sprite implements UIInteractiveCharacter {

	private UIInteractiveCharacterStateMarker state;
	private UIInteractiveCharacterBodyBox bb;
	private PlayScreen ps;

	/** if true, mario will go far beyond the map */
	private static final boolean ALLOW_EXCEED_MAP = false;

	public AbstractCharacter(PlayScreen ps, String textureName) {
		super(ps.getAtlas().findRegion(textureName));
		this.ps = ps;
		state = new UIInteractiveCharacterStateMarker();
		state.setX(StateEnum.STAND);
		state.setY(StateEnum.STAND);

		bb = new UIInteractiveCharacterBodyBox(this);

		setBounds(0, 0, ppm(16), ppm(16));
		setRegion(bb.getFrame(0));
	}

	

	
	
	@Override
	public void render(float delta) {
		UIInteractiveCharacterBodyBox bb = getBodyBox();
		UIInteractiveCharacterStateMarker state = getState();
		Vector2 pos = bb.getBody().getPosition();
		Vector2 lv = bb.getBody().getLinearVelocity();
				
		setPosition(pos.x - getWidth() / 2, pos.y - getHeight() / 2);
		setRegion(bb.getFrame(delta));


		// =================
		// =================

		if (!isAllowExceedMap()) {
			// =====================
			// if character has some x-linear-velocity that may take him far left, stop him
			// =====================
			if (pos.x < ppm(5) && lv.x < 0) {
				lv.x = 0f;
				bb.getBody().setLinearVelocity(lv);
			}
		}

	}

	
	@Override
	public void follow(OrthographicCamera cam) {
		UIInteractiveCharacterBodyBox bb = getBodyBox();
		UIInteractiveCharacterStateMarker state = getState();
		Vector2 pos = bb.getBody().getPosition();
		Vector2 lv = bb.getBody().getLinearVelocity();
		if (!isAllowExceedMap()) {
			// =====================
			// prevent camera to go behind the map <---
			// =====================
			if (pos.x > ps.getViewport().getWorldWidth() / 2)
				ps.getCamera().position.x = pos.x;
		}
		
	}
	
	@Override
	public void draw(Batch batch) {
		super.draw(batch);
	}

	@Override
	public void stopXVelocity() {

	}

	@Override
	public void stopYVelocity() {

	}

	public boolean isAllowExceedMap() {
		return ALLOW_EXCEED_MAP;
	}

	@Override
	public void onInteract(UIInteractiveObject o) {

	}

	@Override
	public boolean isDestroyed() {
		return false;
	}

	@Override
	public void setCategoryFilter(short categoryBits) {

	}

	@Override
	public void moveRight(float delta) {

	}

	@Override
	public void moveLeft(float delta) {

	}

	@Override
	public UIInteractiveCharacterStateMarker getState() {
		return state;
	}

	@Override
	public PlayScreen getPlayScreen() {
		return ps;
	}

	@Override
	public Sprite getSprite() {
		return this;
	}

	@Override
	public UIInteractiveCharacterBodyBox getBodyBox() {
		return bb;
	}

}
