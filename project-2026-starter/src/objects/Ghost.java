package objects;

import pt.iscte.poo.utils.Direction;
import pt.iscte.poo.utils.Point2D;

public class Ghost extends Actor {

    public Ghost(Point2D position, Direction facing) {
        super(position, facing);
    }

    @Override
    public String getName() {
        return imageName("Ghost");
    }

    @Override
    public boolean passesThrough(GameObject o) {
        return o instanceof Wall || o instanceof Flag;
    }

    @Override
    public void playerMoved(Direction d) {
        move(d.opposite());
    }

    @Override
    public void interact(){
        for (GameObject o : getRoom().getObjectsAt(getPosition())) {
            if(o instanceof Baba || o instanceof Flag){
                getRoom().killPlayer();
            }
        }
    }
}
