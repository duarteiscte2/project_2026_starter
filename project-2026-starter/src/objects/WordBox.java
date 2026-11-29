package objects;

import pt.iscte.poo.utils.Direction;
import pt.iscte.poo.utils.Point2D;

public class WordBox extends Word{

    public WordBox(Point2D position){
        super(position);
    }

    @Override
    public String getName(){
        return "word-box";
    }

    public String getRule(Direction d) {
        Point2D isPosition = getPosition().plus(d.asVector());
        Point2D propertyPosition = isPosition.plus(d.asVector());
        Word is = getRoom().getWordAt(isPosition);
        Word property = getRoom().getWordAt(propertyPosition);
        if (is instanceof WordIs && property instanceof PropertyWord)
            return ((PropertyWord) property).getProperty();
        return null;
    }
}
