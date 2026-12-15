package io.github.jaklbela.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.ScreenAdapter;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.utils.ScreenUtils;

import java.util.ArrayList;

import io.github.jaklbela.GameResources;
import io.github.jaklbela.Main;
import io.github.jaklbela.managers.MemoryManager;
import io.github.jaklbela.view.ButtonView;
import io.github.jaklbela.view.ImageView;
import io.github.jaklbela.view.MovingBackgroundView;
import io.github.jaklbela.view.TextView;

public class SettingsScreen extends ScreenAdapter {
    Main mainClass;

    MovingBackgroundView backgroundView;
    TextView titleView;
    ButtonView returnButton;
    ImageView blackoutView;
    TextView musicSettingsView;
    TextView soundsSettingsView;
    TextView clearRecordsView;

    public SettingsScreen(Main mainClass) {
        this.mainClass = mainClass;

        backgroundView = new MovingBackgroundView(GameResources.BACKGROUND_TEXTURE);
        titleView = new TextView(mainClass.largeWhiteFont, 256, 956, "Settings");
        blackoutView = new ImageView(85, 365, GameResources.MIDDLE_BACKGROUND_TEXTURE);
        musicSettingsView = new TextView(mainClass.commonWhiteFont, 173, 717, "music " + translateStateToText(MemoryManager.loadMusicSettings()));
        soundsSettingsView = new TextView(mainClass.commonWhiteFont, 173, 658, "sound " + translateStateToText(MemoryManager.loadSoundSettings()));
        clearRecordsView = new TextView(mainClass.commonWhiteFont, 173, 599, "clear records");
        returnButton = new ButtonView(
            280, 447,
            160, 70,
            mainClass.commonBlackFont,
            GameResources.SHORT_BUTTON_TEXTURE,
            "Return"
        );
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
        blackoutView.draw(mainClass.batch);
        returnButton.draw(mainClass.batch);
        musicSettingsView.draw(mainClass.batch);
        soundsSettingsView.draw(mainClass.batch);
        clearRecordsView.draw(mainClass.batch);

        mainClass.batch.end();
    }

    private void handleInput() {
        if (Gdx.input.justTouched()) {
            mainClass.touch = mainClass.camera.unproject(
                new Vector3(Gdx.input.getX(),
                    Gdx.input.getY(), 0)
            );

            if (returnButton.isPressed(mainClass.touch.x, mainClass.touch.y)) {
                mainClass.setScreen(mainClass.menuScreen);
            }
            if (musicSettingsView.isPressed(mainClass.touch.x, mainClass.touch.y)) {
                MemoryManager.saveMusicSettings(!MemoryManager.loadMusicSettings());
                musicSettingsView.setText("music " + translateStateToText(MemoryManager.loadMusicSettings()));
                mainClass.audioManager.updateMusicFlag();
            }
            if (soundsSettingsView.isPressed(mainClass.touch.x, mainClass.touch.y)) {
                MemoryManager.saveSoundSettings(!MemoryManager.loadSoundSettings());
                soundsSettingsView.setText("sound " + translateStateToText(MemoryManager.loadSoundSettings()));
            }
            if (clearRecordsView.isPressed(mainClass.touch.x, mainClass.touch.y)) {
                MemoryManager.saveTableOfRecords(new ArrayList<>());
                clearRecordsView.setText("clear record (cleared)");
            }
        }
    }

    private String translateStateToText(boolean state) {
        return state ? "ON" : "OFF";
    }
}
