package objects;

import pt.iscte.poo.game.Room;
import pt.iscte.poo.utils.Point2D;


public class Wall extends StaticObject {
    public Wall(Point2D position){
        super(position);
    }

    @Override
    public String getName(){
        return "wall";
    }

    @Override
    public boolean isSolid(){
        return true;
    }

    @Override
    public void destroy() {
        Room room = getRoom();
        room.removeObject(this);
        room.addObject(new CrackedWall(getPosition()));
    }
}
