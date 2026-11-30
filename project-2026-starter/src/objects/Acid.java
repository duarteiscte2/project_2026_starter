package objects;

import pt.iscte.poo.utils.Point2D;

public class Acid extends MovableObject{
    public Acid(Point2D position) {
        super(position);
    }

    @Override
    public String getName() {
        return "acid";
    }
    @Override
    public void pushedBy(GameObject object) {
        if(object instanceof Baba){
            getRoom().killPlayer();
        }
    }

    @Override
    public boolean passesThrough(GameObject o){
        return o instanceof Rock;
    }

    @Override
    public void interact(){
        for(GameObject o : getRoom().getObjectsAt(getPosition())){
            if(o instanceof Rock){
                o.destroy();
            }
        }
    }
}
