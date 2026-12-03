package pt.uma.tpsi.ad.game;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import pt.uma.tpsi.ad.entities.Crystal;
import pt.uma.tpsi.ad.entities.Player;

public class Game extends ApplicationAdapter {
    private static final float PLAYER_SCALE = 0.5f;

    private SpriteBatch batch;
    private BackgroundManagement backgroundManagement;
    private BitmapFont font;
    private Player player;
    private Crystal crystal;

    @Override
    public void create() {
        Gdx.graphics.setWindowedMode(1280, 720);
        batch = new SpriteBatch();
        backgroundManagement = new BackgroundManagement(batch);
        font = new BitmapFont(Gdx.files.internal("gamefont.fnt"),
                Gdx.files.internal("gamefont.png"), false);
        player = new Player(batch);
        player.create();
        crystal = new Crystal(batch);
        crystal.create();
    }

    @Override
    public void render() {
        float delta = Gdx.graphics.getDeltaTime();
        player.update(delta);
        batch.begin();
        backgroundManagement.render(batch);
        player.render(PLAYER_SCALE);
        crystal.render();
        font.draw(batch, "Crystal Cavern - ponto de partida", 24, 690);
        batch.end();

    }

    @Override
    public void dispose() {
        backgroundManagement.dispose();
        crystal.dispose();
        font.dispose();
        batch.dispose();
    }
}
