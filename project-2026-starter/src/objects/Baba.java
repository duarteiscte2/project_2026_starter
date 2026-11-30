package objects;

import pt.iscte.poo.gui.ImageTile;
import pt.iscte.poo.utils.Direction;
import pt.iscte.poo.utils.Point2D;

import java.util.Random;

public class Baba extends Actor {

    public Baba(Point2D position, Direction facing) {
        super(position, facing);
    }

    @Override
    public String getName() {
        return imageName("baba");
    }

    @Override
    public boolean passesThrough (GameObject o) {
        return o.isGoal();
    }

    @Override
    public void destroy() {
        getRoom().killPlayer();
    }

    public boolean isOnGoal() {
        return getRoom().hasGoalAt(getPosition());
    }
}
