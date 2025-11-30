package Moves;

import ru.ifmo.se.pokemon.*;

public class FireBlast extends SpecialMove {
    public FireBlast() {
        super (Type.FIRE, 110, 85);

    }

    @Override
    protected void applyOppEffects(Pokemon p) {
        if (Math.random() <= 0.1) { // 10% chance
            Effect.burn(p);
        }
    }

        @Override
    protected String describe() {
        return "uses Fire Blast";
    }

    
}
