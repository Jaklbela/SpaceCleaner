package io.github.jaklbela.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.ScreenAdapter;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.utils.ScreenUtils;

import java.util.ArrayList;

import io.github.jaklbela.ContactManager;
import io.github.jaklbela.GameResources;
import io.github.jaklbela.GameSession;
import io.github.jaklbela.GameSettings;
import io.github.jaklbela.Main;
import io.github.jaklbela.objects.BulletObject;
import io.github.jaklbela.objects.ShipObject;
import io.github.jaklbela.objects.TrashObject;
import io.github.jaklbela.view.ButtonView;
import io.github.jaklbela.view.ImageView;
import io.github.jaklbela.view.LivesView;
import io.github.jaklbela.view.MovingBackgroundView;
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

        movingBackgroundView = new MovingBackgroundView(GameResources.BACKGROUND_TEXTURE);
        top = new ImageView(0, 1180, GameResources.TOP_TEXTURE);
        lives = new LivesView(305, 1215);
        score = new TextView(mainClass.commonWhiteFont, 50, 1215);
        pause = new ButtonView(605, 1200, 46, 54, GameResources.PAUSE_TEXTURE);
    }

    @Override
    public void show() {
        gameSession.startGame();
    }

    @Override
    public void render(float delta) {
        mainClass.stepWorld();
        handleInput();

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
        }

        movingBackgroundView.move();

        updateTrash();
        updateBullet();
        if (!ship.isAlive()) {
            System.out.println("Game Over");
        }
        lives.setLeftLives(ship.getLives());
        score.setText("Score: " + 0);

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
        mainClass.batch.end();
    }

    private void handleInput() {
        if (Gdx.input.isTouched()) {
            mainClass.touch = mainClass.camera.unproject(
                new Vector3(Gdx.input.getX(),
                    Gdx.input.getY(), 0)
            );
            ship.move(mainClass.touch);
        }
    }

    private void updateTrash() {
        for (int i = 0; i < trashArray.size(); i++) {
            if (trashArray.get(i).hasToBeDestroyed()) {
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

}
