package objects;

import pt.iscte.poo.utils.Direction;
import pt.iscte.poo.utils.Point2D;

public class Box extends GameObject implements Pushable {
    private boolean inHole = false;

    public Box(Point2D position){
        super(position);
    }

    @Override
    public String getName(){
        return "box";
    }

    @Override
    public int getLayer() {
        return 2;
    }

    @Override
    public boolean isPushable(){
        return !inHole && getRoom().hasRule("MOVE");
    }

    @Override
    public boolean canMove(Direction d) {
        Point2D next = getPosition().plus(d.asVector());
        return canEnter(next, d);
    }

    @Override
    public void push(Direction d) {
        moveAndPush(d);
    }

    @Override
    public boolean isSolid(){
        return !inHole && getRoom().hasRule("STOP");
    }
    @Override
    public boolean isGoal(){
        return getRoom().hasRule("WIN");
    }

    public void fillHole() {
        inHole = true;
    }
}
