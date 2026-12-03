package io.github.jaklbela.view;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.GlyphLayout;

public class ButtonView extends View {
    public BitmapFont font;
    public String text;
    public Texture texture;
    public float textX, textY;

    public ButtonView (float x, float y, float width, float height, BitmapFont font, String pathToTexture, String text) {
        super(x,y,width,height);
        this.text = text;
        this.font = font;

        texture = new Texture(pathToTexture);

        GlyphLayout glyphLayout = new GlyphLayout(font, text);
        float textWidth = glyphLayout.width;
        float textHeight = glyphLayout.height;

        textX = x + (width - textWidth) / 2;
        textY = y + (height + textHeight) / 2;
    }

    public ButtonView (float x, float y, float width, float height, String pathToTexture) {
        super(x,y,width,height);
        texture = new Texture(pathToTexture);
    }

    @Override
    public void draw(Batch batch){
        batch.draw(texture, x, y, width, height);
        if (font != null) font.draw(batch, text, textX, textY);
    }

    @Override
    public void dispose() {
        texture.dispose();
        if (font != null) font.dispose();
    }
}
