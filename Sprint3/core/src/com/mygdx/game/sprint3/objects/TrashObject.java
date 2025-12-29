package com.mygdx.game.sprint3.objects;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.World;
import com.mygdx.game.sprint3.GameSettings;

import java.util.Random;

public class TrashObject extends GameObject {
    private static final int paddingHorizontal = 30;
    
    private int livesLeft;
    private float waveOffset; 
    private float amplitude;  
    private float frequency;  
    private float initialY;   
    private float initialX;   
    private float time;       
    
    public TrashObject(int width, int height, String texturePath, World world) {
        super(
                texturePath,
                width / 2 + paddingHorizontal + (new Random()).nextInt((GameSettings.SCREEN_WIDTH - 2 * paddingHorizontal - width)),
                GameSettings.SCREEN_HEIGHT + height / 2,
                width, height,
                GameSettings.TRASH_BIT,
                world
        );
        
        body.setLinearVelocity(new Vector2(0, -GameSettings.TRASH_VELOCITY));
        livesLeft = 1;

        Random rand = new Random();
        waveOffset = rand.nextFloat() * 100f;
        amplitude = rand.nextFloat() * 50f + 20f; 
        frequency = rand.nextFloat() * 0.02f + 0.01f; 
        time = 0;
        initialY = getY();
        initialX = getX();
    }
    
    @Override
    public void draw(com.badlogic.gdx.graphics.g2d.SpriteBatch batch) {
        updateSinusoidalMovement();
        super.draw(batch);
    }
    
    private void updateSinusoidalMovement() {
        time += 0.1f; 
        
        float waveX = (float) Math.sin(time * frequency + waveOffset) * amplitude;
        float waveY = -GameSettings.TRASH_VELOCITY * (0.7f + 0.3f * (float)Math.sin(time * 0.05f));
        float newX = initialX + waveX;
        float newY = initialY + waveY * time;
        
        body.setTransform(newX * GameSettings.SCALE, newY * GameSettings.SCALE, 0);
    }

    public boolean isAlive() {
        return livesLeft > 0;
    }

    @Override
    public void hit() {
        livesLeft--;
    }

    public boolean isInFrame() {
        return getY() + height / 2 > 0;
    }
}