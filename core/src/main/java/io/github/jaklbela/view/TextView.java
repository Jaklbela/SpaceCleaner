package io.github.jaklbela.view;

import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.GlyphLayout;

public class TextView extends View {
    public BitmapFont font;
    public String text;

    public TextView(BitmapFont bitmapFont, float x, float y) {
        super(x,y);
        this.font = bitmapFont;
    }

    public TextView(BitmapFont bitmapFont, float x, float y, String text) {
        super(x,y);
        this.font = bitmapFont;
        this.text = text;

        GlyphLayout glyphLayout = new GlyphLayout(font, text);
        width = glyphLayout.width;
        height = glyphLayout.height;
    }

    public void setText(String text) {
        this.text = text;
        GlyphLayout glyphLayout = new GlyphLayout(font, text);
        width = glyphLayout.width;
        height = glyphLayout.height;
    }

    @Override
    public void draw(Batch batch){
        font.draw(batch, text, x, y + height);
    }

    @Override
    public void dispose() {
        font.dispose();
    }
}
