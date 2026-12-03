package io.github.jaklbela.view;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Batch;

import io.github.jaklbela.GameSettings;

public class MovingBackgroundView extends View{
    Texture texture;
    int textureY1, textureY2;
    int speed = 2;

    public MovingBackgroundView(String pathToTexture) {
        super(0, 0);
        textureY1 = 0;
        textureY2 = GameSettings.SCR_HEIGHT;
        texture = new Texture(pathToTexture);
    }

    public void move() {
        textureY1 -= speed;
        textureY2 -= speed;

        if (textureY1 <= -GameSettings.SCR_HEIGHT) {
            textureY1 = GameSettings.SCR_HEIGHT;
        }
        if (textureY2 <= -GameSettings.SCR_HEIGHT) {
            textureY2 = GameSettings.SCR_HEIGHT;
        }

    }

    @Override
    public void draw(Batch batch){
        batch.draw(texture, 0, textureY1, GameSettings.SCR_WIDTH, GameSettings.SCR_HEIGHT);
        batch.draw(texture, 0, textureY2, GameSettings.SCR_WIDTH, GameSettings.SCR_HEIGHT);
    }

    @Override
    public void dispose() {
        texture.dispose();
    }
}
