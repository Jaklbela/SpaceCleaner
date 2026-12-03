package io.github.jaklbela.objects;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.physics.box2d.World;
import com.badlogic.gdx.utils.TimeUtils;

import io.github.jaklbela.GameSettings;

public class ShipObject extends GameObject {

    long lastShotTime;
    int lives;

    public ShipObject(String texturePath, int x, int y, int width, int height, World world) {
        super(texturePath, x, y, width, height, GameSettings.SHIP_BIT, world);
        body.setLinearDamping(10);
        lastShotTime = 0;
        lives = 3;
    }

    public void move(Vector3 vector3) {
        body.applyForceToCenter(new Vector2(
            (vector3.x - getX()) * GameSettings.SHIP_FORCE_RATIO,
            (vector3.y - getY()) * GameSettings.SHIP_FORCE_RATIO),
            true);
    }

    private void putInFrame() {
        if (getY() > (GameSettings.SCR_HEIGHT / 2f - height / 2f)) {
            setY((int) ( GameSettings.SCR_HEIGHT / 2f - height / 2f));
        }
        if (getY() <= (height / 2f)) {
            setY(height / 2);
        }
        if (getX() < (-width / 2f)) {
            setX(GameSettings.SCR_WIDTH);
        }
        if (getX() > (GameSettings.SCR_WIDTH + width / 2f)) {
            setX(0);
        }
    }

    public boolean needToShoot() {
        if (TimeUtils.millis() - lastShotTime >= GameSettings.BULLET_COOLDOWN) {
            lastShotTime = TimeUtils.millis();
            return true;
        }
        return false;
    }

    @Override
    public void draw(SpriteBatch batch) {
        putInFrame();
        super.draw(batch);
    }

    @Override
    public void hit() {
        lives--;
    }

    public int getLives() {
        return lives;
    }

    public boolean isAlive() {
        return lives > 0;
    }
}
