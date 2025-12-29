package com.mygdx.game.sprint3.objects;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.physics.box2d.World;
import com.badlogic.gdx.utils.TimeUtils;
import com.mygdx.game.sprint3.GameSettings;

public class ShipObject extends GameObject {
    long lastShotTime;
    int livesLeft;
    private int shotMode; 
    private int tapCount; 
    private long lastTapTime;
    private final long TAP_THRESHOLD = 300; 
    
    public ShipObject(int x, int y, int width, int height, String texturePath, World world) {
        super(texturePath, x, y, width, height, GameSettings.SHIP_BIT, world);
        body.setLinearDamping(10);
        livesLeft = 3;
        shotMode = 0; 
        tapCount = 0;
        lastTapTime = 0;
    }

    @Override
    public void draw(SpriteBatch batch) {
        putInFrame();
        super.draw(batch);
    }

    public void move(Vector3 vector3) {
        body.applyForceToCenter(new Vector2(
                        (vector3.x - getX()) * GameSettings.SHIP_FORCE_RATIO,
                        (vector3.y - getY()) * GameSettings.SHIP_FORCE_RATIO),
                true
        );
    }

    private void putInFrame() {
        if (getY() > (GameSettings.SCREEN_HEIGHT / 2f - height / 2f)) {
            setY((int) (GameSettings.SCREEN_HEIGHT / 2f - height / 2f));
        }
        if (getY() <= (height / 2f)) {
            setY(height / 2);
        }
        if (getX() < (-width / 2f)) {
            setX(GameSettings.SCREEN_WIDTH);
        }
        if (getX() > (GameSettings.SCREEN_WIDTH + width / 2f)) {
            setX(0);
        }
    }
    
    public void handleTap() {
        long currentTime = TimeUtils.millis();
        
        if (currentTime - lastTapTime < TAP_THRESHOLD) {
            tapCount++;
            if (tapCount >= 2) {
                shotMode = 1;
                tapCount = 0;
                new Thread(() -> {
                    try {
                        Thread.sleep(3000);
                        shotMode = 0;
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }).start();
            }
        } else {
            tapCount = 1;
        }
        
        lastTapTime = currentTime;
    }
    
    public boolean needToShoot() {
        long coolDown = getShootingCoolDown();
        
        if (TimeUtils.millis() - lastShotTime >= coolDown) {
            lastShotTime = TimeUtils.millis();
            return true;
        }
        return false;
    }
    
    private long getShootingCoolDown() {
        switch (shotMode) {
            case 0: 
                return GameSettings.SHOOTING_COOL_DOWN;
            case 1: 
                return GameSettings.SHOOTING_COOL_DOWN / 3; 
            default:
                return GameSettings.SHOOTING_COOL_DOWN;
        }
    }
    
    public int getShotMode() {
        return shotMode;
    }
    
    public String getShotModeText() {
        switch (shotMode) {
            case 0: return "STANDARD";
            case 1: return "RAPID FIRE!";
            default: return "UNKNOWN";
        }
    }

    @Override
    public void hit() {
        livesLeft--;
        shotMode = 0;
        tapCount = 0;
    }

    public int getLiveLeft() {
        return livesLeft;
    }

    public boolean isAlive() {
        return livesLeft > 0;
    }
}