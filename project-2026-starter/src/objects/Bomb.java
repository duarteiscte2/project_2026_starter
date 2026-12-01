package objects;

import pt.iscte.poo.game.GameEngine;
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
        if(object instanceof Baba && lit == false){
            lit = true;
            ticksLeft = FUSE_TICKS;
        }
    }

    @Override
    public void tick() {
        if(lit == false){
            return;
        }
        ticksLeft--;
        if(ticksLeft <= 0){
            explode();
        }
    }

    private void explode() {
        for(int dx = -1; dx <= 1; dx++){
            for(int dy = -1; dy <= 1; dy++){
                Point2D p = new Point2D(getPosition().getX() + dx, getPosition().getY() + dy);
                for (GameObject o : getRoom().getObjectsAt(p)) {
                    if(o!=this){
                        o.destroy();
                    }
                }
            }
        }
        getRoom().removeObject(this);
    }
}
