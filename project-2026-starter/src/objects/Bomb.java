package objects;

import pt.iscte.poo.utils.Point2D;

public class Bomb extends MovableObject{
    private static final int FUSE_TICKS = 10;
    private boolean lit = false;
    private int ticksLeft;

    public Bomb(Point2D position){
        super(position);
    }

    @Override
    public String getName(){
        return "bomb";
    }

    @Override
    public void pushedBy(GameObject object) {
        if(object instanceof Baba && !lit){
            lit = true;
            ticksLeft = FUSE_TICKS;
        }
    }
}
