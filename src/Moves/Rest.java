package Moves;
import ru.ifmo.se.pokemon.*;

public class Rest extends StatusMove {
    public Rest () {
        super(Type.PSYCHIC, 85, 100);
    }

    @Override
    protected String describe() {
        return "uses Rest";
    }

}
