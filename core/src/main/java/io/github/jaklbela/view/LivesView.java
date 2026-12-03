package io.github.jaklbela.view;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Batch;

import io.github.jaklbela.GameResources;

public class LivesView extends View {
    private static int padding = 6;
    private Texture texture;
    private int livesLeft;

    public LivesView (float x, float y) {
        super(x,y);
        texture = new Texture(GameResources.LIFE_TEXTURE);
        this.width = texture.getWidth();
        this.height = texture.getHeight();
        livesLeft = 0;
    }

    public void setLeftLives(int leftLives) {
        this.livesLeft = leftLives;
    }

    @Override
    public void draw(Batch batch){
        if (livesLeft > 0) batch.draw(texture, x + (texture.getWidth() + padding), y, width, height);
        if (livesLeft > 1) batch.draw(texture, x, y, width, height);
        if (livesLeft > 2) batch.draw(texture, x + 2 * (texture.getWidth() + padding), y, width, height);
    }

    @Override
    public void dispose() {
        texture.dispose();
    }
}
