package io.github.jaklbela.view;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Batch;

public class ImageView extends View{
    public Texture texture;

    public ImageView (float x, float y, String pathToTexture) {
        super(x,y);
        texture = new Texture(pathToTexture);
        this.width = texture.getWidth();
        this.height = texture.getHeight();
    }

    @Override
    public void draw(Batch batch){
        batch.draw(texture, x, y, width, height);
    }

    @Override
    public void dispose() {
        texture.dispose();
    }
}
