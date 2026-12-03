package pt.uma.tpsi.ad.entities;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import pt.uma.tpsi.ad.game.Animator;

/** TODO: design and implement the player. */
public class Player {
    private static final float SPEED = 240f;
    private float x;
    private int y;
    private Animator animator;
    private SpriteBatch batch;


    public Player (SpriteBatch batch) {
        this.batch = batch;
    }

    public void create() {
        x = 600;
        y = 10;
        animator = new Animator(batch, "player.png", 4, 1);
        animator.create();
        // TODO: initialize the player.
    }

    public void update(float delta) {
        if (Gdx.input.isKeyPressed(Input.Keys.LEFT)) {
            animator.setFlip(true);
            x -= SPEED * delta;
        }
        if (Gdx.input.isKeyPressed(Input.Keys.RIGHT)) {
            animator.setFlip(false);
            x += SPEED * delta;
        }
    }

    public void render() {
        render(1f);
    }

    public void render(float scale) {
        animator.render(Math.round(x), y, scale);
        // TODO: draw the player.
    }
}
