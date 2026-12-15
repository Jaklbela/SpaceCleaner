package io.github.jaklbela;

import com.badlogic.gdx.utils.TimeUtils;

import java.util.ArrayList;

import io.github.jaklbela.managers.MemoryManager;

public class GameSession {
    long sessionStartTime;
    long nextTrashSpawnTime;
    long pauseStartTime;
    public GameState state;
    private int score;
    int destructedTrashCount;

    public GameSession() {}

    public void startGame() {
        state = GameState.PLAYING;
        sessionStartTime = TimeUtils.millis();
        nextTrashSpawnTime = sessionStartTime +
            (long) ((GameSettings.TRASH_SPAWN_COOLDOWN) * getTrashPeriodCoolDown());
        score = 0;
        destructedTrashCount = 0;
    }

    public boolean shouldSpawnTrash() {
        if (nextTrashSpawnTime <= TimeUtils.millis()) {
            nextTrashSpawnTime = TimeUtils.millis() +
                (long) (GameSettings.TRASH_SPAWN_COOLDOWN * getTrashPeriodCoolDown());
            return true;
        }
        return false;
    }

    private float getTrashPeriodCoolDown() {
        return (float) Math.exp(-0.001 * (TimeUtils.millis() - sessionStartTime + 1) / 1000);
    }

    public void pauseGame() {
        state = GameState.PAUSED;
        pauseStartTime = TimeUtils.millis();
    }

    public void resumeGame() {
        state = GameState.PLAYING;
        sessionStartTime += TimeUtils.millis() - pauseStartTime;
    }

    public void endGame() {
        setScore();
        state = GameState.ENDED;
        ArrayList<Integer> recordsTable = MemoryManager.loadTableOfRecords();
        if (recordsTable == null) {
            recordsTable = new ArrayList<>();
        }
        int foundIdx = 0;
        for (;foundIdx < recordsTable.size(); foundIdx++) {
            if (recordsTable.get(foundIdx) < getScore()) break;
        }
        recordsTable.add(foundIdx, getScore());
        MemoryManager.saveTableOfRecords(recordsTable);
    }

    public void destructionUpdate() {
        destructedTrashCount++;
    }

    public void setScore() {
        score = ((int) ((TimeUtils.millis() - sessionStartTime) / 100) + (destructedTrashCount * 100));
    }

    public int getScore() {
        return score;
    }
}
