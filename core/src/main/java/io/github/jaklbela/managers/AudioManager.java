package io.github.jaklbela.managers;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.audio.Sound;

import io.github.jaklbela.GameResources;

public class AudioManager {
    public boolean isMusicOn;
    public boolean isSoundOn;

    public Music backgroundMusic;
    public Sound shootSound;
    public Sound explosionSound;

    public AudioManager() {
        backgroundMusic = Gdx.audio.newMusic(Gdx.files.internal(GameResources.BACKGROUND_MUSIC));
        shootSound = Gdx.audio.newSound(Gdx.files.internal(GameResources.SHOOT_SOUND));
        explosionSound = Gdx.audio.newSound(Gdx.files.internal(GameResources.EXPLOSION_SOUND));

        backgroundMusic.setVolume(0.7f);
        backgroundMusic.setLooping(true);

        updateSoundFlag();
        updateMusicFlag();
    }

    public void updateSoundFlag() {
        isSoundOn = MemoryManager.loadSoundSettings();
    }

    public void updateMusicFlag() {
        isMusicOn = MemoryManager.loadMusicSettings();

        if (isMusicOn) backgroundMusic.play();
        else backgroundMusic.stop();
    }
}
