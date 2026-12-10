package io.github.jaklbela.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.ScreenAdapter;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.utils.ScreenUtils;

import io.github.jaklbela.GameResources;
import io.github.jaklbela.GameSettings;
import io.github.jaklbela.GameState;
import io.github.jaklbela.Main;
import io.github.jaklbela.objects.BulletObject;
import io.github.jaklbela.objects.TrashObject;
import io.github.jaklbela.view.ButtonView;
import io.github.jaklbela.view.MovingBackgroundView;
import io.github.jaklbela.view.TextView;

public class MenuScreen extends ScreenAdapter {
    Main mainClass;

    MovingBackgroundView backgroundView;
    TextView titleView;
    ButtonView startButton;
    ButtonView settingsButton;
    ButtonView exitButton;

    public MenuScreen(Main mainClass) {
        this.mainClass = mainClass;

        backgroundView = new MovingBackgroundView(GameResources.BACKGROUND_TEXTURE);
        titleView = new TextView(mainClass.largeWhiteFont, 180, 960, "Space Cleaner");
        startButton = new ButtonView(140, 646, 440, 70, mainClass.commonBlackFont, GameResources.LONG_BUTTON_TEXTURE, "Start");
        settingsButton = new ButtonView(140, 551, 440, 70, mainClass.commonBlackFont, GameResources.LONG_BUTTON_TEXTURE, "Settings");
        exitButton = new ButtonView(140, 456, 440, 70, mainClass.commonBlackFont, GameResources.LONG_BUTTON_TEXTURE, "Exit");
    }

    @Override
    public void render(float delta) {
        handleInput();

        mainClass.camera.update();
        mainClass.batch.setProjectionMatrix(mainClass.camera.combined);
        ScreenUtils.clear(Color.CLEAR);

        mainClass.batch.begin();

        backgroundView.draw(mainClass.batch);
        titleView.draw(mainClass.batch);
        startButton.draw(mainClass.batch);
        settingsButton.draw(mainClass.batch);
        exitButton.draw(mainClass.batch);

        mainClass.batch.end();
    }

    private void handleInput() {
        if (Gdx.input.justTouched()) {
            mainClass.touch = mainClass.camera.unproject(
                new Vector3(Gdx.input.getX(),
                    Gdx.input.getY(), 0)
            );

            if (startButton.isPressed(mainClass.touch.x, mainClass.touch.y)) {
                mainClass.setScreen(mainClass.gameScreen);
            }
            if (exitButton.isPressed(mainClass.touch.x, mainClass.touch.y)) {
                Gdx.app.exit();
            }
            if (settingsButton.isPressed(mainClass.touch.x, mainClass.touch.y)) {
                mainClass.setScreen(mainClass.settingsScreen);
            }
        }
    }
}
