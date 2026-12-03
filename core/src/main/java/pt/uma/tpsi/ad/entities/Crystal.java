package pt.uma.tpsi.ad.entities;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import pt.uma.tpsi.ad.game.Animator;

/** TODO: design and implement a collectible crystal. */
public class Crystal {
    private static final float SCALE = 0.15f;
    private static final int TOP_MARGIN = 16;

    private final Animator animator;

    public Crystal(SpriteBatch batch) {
        animator = new Animator(batch, "crystal.png", 4, 1);
    }

    public void create() {
        animator.create();
    }

    public void update(float delta) {
        // TODO: update the crystal.
    }

    public void render() {
        int x = Math.round((Gdx.graphics.getWidth() - animator.getWidth() * SCALE) / 2f);
        int y = Math.round(Gdx.graphics.getHeight() - TOP_MARGIN - animator.getHeight() * SCALE);
        animator.render(x, y, SCALE);
    }

    public void dispose() {
        animator.dispose();
    }
}
