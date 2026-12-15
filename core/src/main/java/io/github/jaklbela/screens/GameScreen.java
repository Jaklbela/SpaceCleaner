package io.github.jaklbela.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.ScreenAdapter;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.utils.ScreenUtils;

import java.util.ArrayList;

import io.github.jaklbela.managers.ContactManager;
import io.github.jaklbela.GameResources;
import io.github.jaklbela.GameSession;
import io.github.jaklbela.GameSettings;
import io.github.jaklbela.GameState;
import io.github.jaklbela.Main;
import io.github.jaklbela.managers.MemoryManager;
import io.github.jaklbela.objects.BulletObject;
import io.github.jaklbela.objects.ShipObject;
import io.github.jaklbela.objects.TrashObject;
import io.github.jaklbela.view.ButtonView;
import io.github.jaklbela.view.ImageView;
import io.github.jaklbela.view.LivesView;
import io.github.jaklbela.view.MovingBackgroundView;
import io.github.jaklbela.view.RecordsListView;
import io.github.jaklbela.view.TextView;

public class GameScreen extends ScreenAdapter {
    Main mainClass;
    ShipObject ship;
    GameSession gameSession;
    ContactManager contactManager;
    ArrayList<TrashObject> trashArray;
    ArrayList<BulletObject> bulletArray;

    MovingBackgroundView movingBackgroundView;
    ImageView top;
    LivesView lives;
    TextView score;
    ButtonView pause;
    RecordsListView recordsListView;
    TextView recordTitles;


    ImageView fullBlackoutView;
    TextView pauseTextView;
    ButtonView homeButton;
    ButtonView homeButtonFromEnd;
    ButtonView continueButton;

    public GameScreen(Main mainClass) {
        this.mainClass = mainClass;
        gameSession = new GameSession();

        trashArray = new ArrayList<>();
        bulletArray = new ArrayList<>();

        contactManager = new ContactManager(mainClass.world);

        ship = new ShipObject(
            GameResources.SHIP_TEXTURE,
            GameSettings.SCR_WIDTH / 2,150,
            GameSettings.SHIP_WIDTH,
            GameSettings.SHIP_HEIGHT,
            mainClass.world);

        recordsListView = new RecordsListView(mainClass.commonWhiteFont, 690);
        recordTitles = new TextView(mainClass.largeWhiteFont, 206, 842, "Last records");

        movingBackgroundView = new MovingBackgroundView(GameResources.BACKGROUND_TEXTURE);
        top = new ImageView(0, 1180, GameResources.TOP_TEXTURE);
        lives = new LivesView(305, 1215);
        score = new TextView(mainClass.commonWhiteFont, 50, 1215);
        pause = new ButtonView(605, 1200, 46, 54, GameResources.PAUSE_TEXTURE);
        fullBlackoutView = new ImageView(0, 0, GameResources.PAUSE_BLACKOUT_TEXTURE);
        pauseTextView = new TextView(mainClass.largeWhiteFont, 282, 842, "Pause");
        homeButton = new ButtonView(
            138, 695,
            200, 70,
            mainClass.commonBlackFont,
            GameResources.SHORT_BUTTON_TEXTURE,
            "Home"
        );
        homeButtonFromEnd = new ButtonView(
            280, 365,
            160, 70,
            mainClass.commonBlackFont,
            GameResources.SHORT_BUTTON_TEXTURE,
            "Home"
        );
        continueButton = new ButtonView(
            393, 695,
            200, 70,
            mainClass.commonBlackFont,
            GameResources.SHORT_BUTTON_TEXTURE,
            "Continue"
        );
    }

    @Override
    public void show() {
        restartGame();
    }

    @Override
    public void render(float delta) {
        handleInput();

        if (gameSession.state == GameState.PLAYING) {
            if (gameSession.shouldSpawnTrash()) {
                TrashObject trashObject = new TrashObject(
                    GameResources.TRASH_TEXTURE,
                    GameSettings.TRASH_WIDTH, GameSettings.TRASH_HEIGHT,
                    mainClass.world);
                trashArray.add(trashObject);
                System.out.println(trashArray.size());
            }

            if (ship.needToShoot()) {
                BulletObject bullet = new BulletObject(
                    GameResources.BULLET_TEXTURE,
                    ship.getX(), ship.getY() + ship.height / 2,
                    GameSettings.BULLET_WIDTH,
                    GameSettings.BULLET_HEIGHT,
                    mainClass.world);
                bulletArray.add(bullet);
                if (mainClass.audioManager.isSoundOn) mainClass.audioManager.shootSound.play(0.8f);
            }

            movingBackgroundView.move();
            mainClass.stepWorld();
            updateTrash();
            updateBullet();
            if (!ship.isAlive()) {
                gameSession.endGame();
                recordsListView.setRecords(MemoryManager.loadTableOfRecords());
            }
            lives.setLeftLives(ship.getLives());
            gameSession.setScore();
            score.setText("Score: " + gameSession.getScore());
        }

        draw();
    }

    private void draw() {
        mainClass.camera.update();
        mainClass.batch.setProjectionMatrix(mainClass.camera.combined);
        ScreenUtils.clear(Color.CLEAR);

        mainClass.batch.begin();
        movingBackgroundView.draw(mainClass.batch);
        ship.draw(mainClass.batch);
        for (TrashObject trash : trashArray) trash.draw(mainClass.batch);
        for (BulletObject bullet : bulletArray) bullet.draw(mainClass.batch);
        top.draw(mainClass.batch);
        lives.draw(mainClass.batch);
        score.draw(mainClass.batch);
        pause.draw(mainClass.batch);

        if (gameSession.state == GameState.PAUSED) {
            fullBlackoutView.draw(mainClass.batch);
            pauseTextView.draw(mainClass.batch);
            homeButton.draw(mainClass.batch);
            continueButton.draw(mainClass.batch);
        } else if (gameSession.state == GameState.ENDED) {
            fullBlackoutView.draw(mainClass.batch);
            recordsListView.draw(mainClass.batch);
            recordTitles.draw(mainClass.batch);
            homeButtonFromEnd.draw(mainClass.batch);
        }

        mainClass.batch.end();
    }

    private void handleInput() {
        if (Gdx.input.isTouched()) {
            mainClass.touch = mainClass.camera.unproject(
                new Vector3(Gdx.input.getX(),
                    Gdx.input.getY(), 0)
            );

            switch (gameSession.state) {
                case PLAYING:
                    if (pause.isPressed(mainClass.touch.x, mainClass.touch.y)) {
                        gameSession.pauseGame();
                    }
                    ship.move(mainClass.touch);
                    break;
                case PAUSED:
                    if (continueButton.isPressed(mainClass.touch.x, mainClass.touch.y)) {
                        gameSession.resumeGame();
                    }
                    if (homeButton.isPressed(mainClass.touch.x, mainClass.touch.y)) {
                        mainClass.setScreen(mainClass.menuScreen);
                    }
                    break;
                case ENDED:
                    if (homeButtonFromEnd.isPressed(mainClass.touch.x, mainClass.touch.y)) {
                        mainClass.setScreen(mainClass.menuScreen);
                    }
            }
        }
    }

    private void updateTrash() {
        for (int i = 0; i < trashArray.size(); i++) {
            if (trashArray.get(i).hasToBeDestroyed()) {
                if (trashArray.get(i).isShot()) {
                    gameSession.destructionUpdate();
                    if (mainClass.audioManager.isSoundOn) mainClass.audioManager.explosionSound.play(0.8f);
                }
                mainClass.world.destroyBody(trashArray.get(i).body);
                trashArray.remove(i--);
            }
        }
    }

    private void updateBullet() {
        for (int i = 0; i < bulletArray.size(); i++) {
            if (bulletArray.get(i).hasToBeDestroyed()) {
                mainClass.world.destroyBody(bulletArray.get(i).body);
                bulletArray.remove(i--);
            }
        }
    }

    private void restartGame() {
        for (int i = 0; i < trashArray.size(); i++) {
            mainClass.world.destroyBody(trashArray.get(i).body);
            trashArray.remove(i--);
        }

        if (ship != null) {
            mainClass.world.destroyBody(ship.body);
        }

        ship = new ShipObject(GameResources.SHIP_TEXTURE,
            GameSettings.SCR_WIDTH / 2,150,
            GameSettings.SHIP_WIDTH,
            GameSettings.SHIP_HEIGHT,
            mainClass.world);

        bulletArray.clear();
        gameSession.startGame();
    }
}
