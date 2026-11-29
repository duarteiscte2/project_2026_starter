package objects;

import pt.iscte.poo.utils.Direction;
import pt.iscte.poo.utils.Point2D;
import pt.iscte.poo.game.Room;

public abstract class MovableObject extends GameObject implements Pushable{

    public MovableObject(Point2D position){
        super(position);
    }

    @Override
    public boolean isPushable(){
        return true;
    }

    @Override
    public boolean canMove(Direction d){
        Point2D NovaPosicao= getPosition().plus(d.asVector());
        return canEnter(NovaPosicao, d);
    }

    @Override
    public void push(Direction d){
        moveAndPush(d);
    }

    @Override
    public int getLayer(){
        return 2;
    }
}
