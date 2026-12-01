package objects;

import pt.iscte.poo.game.Room;
import pt.iscte.poo.gui.ImageTile;
import pt.iscte.poo.utils.Direction;
import pt.iscte.poo.utils.Point2D;

public abstract class GameObject implements ImageTile {
    private Point2D position;
    private Room room;
    public GameObject(Point2D position){
        this.position=position;
    }

    public Room getRoom() {
        return room;
    }

    @Override
    public Point2D getPosition() {
        return position;
    }

    public void setPosition(Point2D position) {
        this.position = position;
    }

    public void setRoom(Room room) {
        this.room = room;
    }
    public boolean isSolid(){
        return false;
    }
    public boolean isGoal(){
        return false;
    }

    public boolean canEnter(Point2D p, Direction d){
        if(!room.isInside(p)){
            return false;
        }
        for(GameObject o : room.getObjectsAt(p)){
            if(passesThrough(o)){
                continue;
            }
            if(isPushable(o)){
                if(!((Pushable) o).canMove(d)){
                    return false;
                }
            }
            else if(o.isSolid()){
                return false;
            }
        }
        return true;
    }

    public void moveAndPush(Direction d){
        Point2D next = position.plus(d.asVector());
        for(GameObject o : room.getObjectsAt(next)){
            if(!passesThrough(o) && isPushable(o)){
                ((Pushable) o).push(d);
                o.pushedBy(this);
            }
        }
        position = next;
    }

    public static boolean isPushable(GameObject o){
        return o instanceof Pushable && ((Pushable) o).isPushable();
    }

    public boolean passesThrough(GameObject o) {
        return false;
    }

    public void pushedBy(GameObject pusher) {}

    public void destroy() {
        room.removeObject(this);
    }

    public void interact() {}

    public void tick() {}

    public void playerMoved(Direction d) {}


}
