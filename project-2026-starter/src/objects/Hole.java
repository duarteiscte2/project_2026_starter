package objects;

import pt.iscte.poo.utils.Point2D;

public class Hole extends StaticObject{
    public Hole(Point2D position){
        super(position);
    }

    @Override
    public String getName(){
        return "hole";
    }

    @Override
    public void interact() {
        for(GameObject o : getRoom().getObjectsAt(getPosition())){
            if(o instanceof Box){
                ((Box) o).fillHole();
                return;
            }
        }
        for(GameObject o : getRoom().getObjectsAt(getPosition())){
            if(o!=this){
                o.destroy();
            }
        }
    }

    @Override
    public void destroy() {}
}
