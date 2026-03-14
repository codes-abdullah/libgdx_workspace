package codes.abdullah.gdx;

public class UIInteractiveCharacterStateMarker {
	public enum StateEnum {
		STAND, RUN, RUN_RIGHT, RUN_LEFT, JUMP_ASC, JUMP_DEC, BREAK
	}
	
	private StateEnum currentYState, previousYState, currentXState, previousXState;
	private float timer;
	
	public float getTimer() {
		return timer;
	}

	public boolean isJumping() {
		return currentYState == StateEnum.JUMP_ASC
				|| currentYState == StateEnum.JUMP_DEC;
	}

	public boolean isRunning() {
		return currentXState == StateEnum.RUN
				||currentXState == StateEnum.RUN_RIGHT
				|| currentXState == StateEnum.RUN_LEFT;
	}

	public boolean isLookingRight() {
		return currentXState == StateEnum.RUN_RIGHT;
	}

	public boolean isLookingLeft() {
		return currentXState == StateEnum.RUN_LEFT;
	}
	
	

	public boolean isBreaking() {
		if (isJumping())
			return false;
		return currentXState == StateEnum.BREAK;
	}
	

	public boolean isX(StateEnum x) {
		return x == currentXState;
	}	
	

	public boolean isY(StateEnum y) {
		return y == currentYState;
	}	
	
	public StateEnum getX() {
		return currentXState;
	}
	
	public StateEnum getY() {
		return currentYState;
	}

	public void setY(StateEnum s) {
		previousYState = currentYState;
		currentYState =s;
	}
	

	public void setX(StateEnum s) {
		previousXState = currentXState;
		currentXState =s;
	}

	public void xCheckpoint() {
		previousYState = currentYState;
	}

	public boolean isYChanged() {
		return previousYState != currentYState;
	}

	public void yCheckpoint() {
		previousXState = currentXState;
	}

	public boolean isXChanged() {
		return previousXState != currentXState;
	}

	public void update(float delta) {
		timer = previousXState == currentXState ? timer + delta : 0;
		xCheckpoint();
	}
}