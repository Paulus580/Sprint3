package com.mygdx.game.sprint3.objects;

import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.World;
import com.mygdx.game.sprint3.GameResources;
import com.mygdx.game.sprint3.GameSettings;

public class BulletObject extends GameObject {
    public boolean wasHit;
    private int bulletType; 
    private float velocityMultiplier;
    
    public BulletObject(int x, int y, int width, int height, String texturePath, World world, int bulletType) {
        super(texturePath, x, y, width, height, GameSettings.BULLET_BIT, world);
        
        this.bulletType = bulletType;
        
        if (bulletType == 0) {

            velocityMultiplier = 1.0f;
            body.setLinearVelocity(new Vector2(0, GameSettings.BULLET_VELOCITY));
        } else {

            velocityMultiplier = 1.5f;
            body.setLinearVelocity(new Vector2(0, GameSettings.BULLET_VELOCITY * 1.5f));
        }
        
        body.setBullet(true);
        wasHit = false;
        
        if (bulletType == 1) {
            this.width = (int)(width * 0.8f);
            this.height = (int)(height * 0.8f);
        }
    }
    
    public BulletObject(int x, int y, int width, int height, String texturePath, World world) {
        this(x, y, width, height, texturePath, world, 0); 
    }

    public boolean hasToBeDestroyed() {
        return wasHit || (getY() - height / 2 > GameSettings.SCREEN_HEIGHT);
    }

    @Override
    public void hit() {
        wasHit = true;
    }
    
    public int getBulletType() {
        return bulletType;
    }
    
    public float getVelocityMultiplier() {
        return velocityMultiplier;
    }
}