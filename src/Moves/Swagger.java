package Moves;

import ru.ifmo.se.pokemon.*;

public class Swagger extends StatusMove {
    public Swagger() {
        super(Type.NORMAL, 0, 85); 
        // Type NORMAL, Power 0, Accuracy 85%
    }

    @Override
    protected void applyOppEffects(Pokemon p) {
        // raise target attack by 2
        Effect e = new Effect()
                .stat(Stat.ATTACK, +2);      // attack +2 stages

        p.addEffect(e);
        //apply confusion
        Effect.confuse(p);
    }

    @Override
    protected String describe() {
        return "uses Swagger";
    }
}
