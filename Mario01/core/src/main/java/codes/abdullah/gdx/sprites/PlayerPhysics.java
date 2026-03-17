package codes.abdullah.gdx.sprites;

import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.physics.box2d.Body;
import static codes.abdullah.gdx.Utils.ppm;
public class PlayerPhysics {

    private final Body body;
    private int groundContacts = 0;
    // Movement tuning
    private float maxSpeedX = ppm(150f);
    private float accelerationForce = ppm(1200f);
    private float airAccelerationForce = ppm(600f);
    private float decelerationForce = ppm(1000f);
    private float airDecelerationForce = ppm(300f);

    // Jump tuning
    private float jumpVelocity = ppm(380f);
    private boolean grounded;
    private boolean jumpRequested;

    // Optional state
    private boolean movingLeft;
    private boolean movingRight;

    public PlayerPhysics(Body body) {
        this.body = body;
    }

    public void update(float delta) {
        float vx = body.getLinearVelocity().x;
        float vy = body.getLinearVelocity().y;

        // 1) Horizontal movement
        if (movingLeft && !movingRight) {
            float force = grounded ? accelerationForce : airAccelerationForce;

            if (vx > -maxSpeedX) {
                body.applyForceToCenter(-force, 0f, true);
            }

        } else if (movingRight && !movingLeft) {
            float force = grounded ? accelerationForce : airAccelerationForce;

            if (vx < maxSpeedX) {
                body.applyForceToCenter(force, 0f, true);
            }

        } else {
            // 2) Deceleration when no input
            float force = grounded ? decelerationForce : airDecelerationForce;

            if (Math.abs(vx) < 0.05f) {
                vx = 0f;
            } else if (vx > 0f) {
                body.applyForceToCenter(-force, 0f, true);
            } else if (vx < 0f) {
                body.applyForceToCenter(force, 0f, true);
            }
        }

        // 3) Clamp horizontal speed
        vx = body.getLinearVelocity().x;
        vy = body.getLinearVelocity().y;

        if (vx > maxSpeedX) vx = maxSpeedX;
        if (vx < -maxSpeedX) vx = -maxSpeedX;

//        body.setLinearVelocity(vx, vy);

        // 4) Jump
        if (jumpRequested && grounded) {
            body.setLinearVelocity(vx, jumpVelocity);
            grounded = false;
        }
        jumpRequested = false;
    }
    
    public void beginGroundContact() {
        groundContacts++;
        grounded = true;
    }

    public void endGroundContact() {
        groundContacts--;
        if (groundContacts <= 0) {
            groundContacts = 0;
            grounded = false;
        }
    }

    public void moveLeft() {
        movingLeft = true;
    }

    public void moveRight() {
        movingRight = true;
    }

    public void stopLeft() {
        movingLeft = false;
    }

    public void stopRight() {
        movingRight = false;
    }

    public void stopHorizontal() {
        movingLeft = false;
        movingRight = false;
    }

    public void jump() {
        jumpRequested = true;
    }

    public void setGrounded(boolean grounded) {
        this.grounded = grounded;
    }

    public boolean isGrounded() {
        return grounded;
    }

    public float getSpeedX() {
        return body.getLinearVelocity().x;
    }

    public float getSpeedY() {
        return body.getLinearVelocity().y;
    }

    public boolean isMovingLeft() {
        return movingLeft;
    }

    public boolean isMovingRight() {
        return movingRight;
    }

    public void setMaxSpeedX(float maxSpeedX) {
        this.maxSpeedX = maxSpeedX;
    }

    public void setAccelerationForce(float accelerationForce) {
        this.accelerationForce = accelerationForce;
    }

    public void setAirAccelerationForce(float airAccelerationForce) {
        this.airAccelerationForce = airAccelerationForce;
    }

    public void setDecelerationForce(float decelerationForce) {
        this.decelerationForce = decelerationForce;
    }

    public void setAirDecelerationForce(float airDecelerationForce) {
        this.airDecelerationForce = airDecelerationForce;
    }

    public void setJumpVelocity(float jumpVelocity) {
        this.jumpVelocity = jumpVelocity;
    }
}