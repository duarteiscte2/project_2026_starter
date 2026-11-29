package objects;

import pt.iscte.poo.utils.Direction;

public interface Pushable {
    boolean isPushable();
    boolean canMove(Direction d);
    void push(Direction d);
}
