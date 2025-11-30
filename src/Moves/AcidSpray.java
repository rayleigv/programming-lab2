package Moves;

import ru.ifmo.se.pokemon.*;

public class AcidSpray extends SpecialMove {
    public AcidSpray() {
        super(Type.POISON, 40, 100);

    }

    @Override
    protected void applyOppEffects(Pokemon p) {
        // Effect: Lower target's Special Defense by 2 stages (always)
        Effect e = new Effect().stat(Stat.SPECIAL_DEFENSE, -2);
        p.addEffect(e);
    }

    @Override
    protected String describe() {
        return "uses Acid Spray";
    }
}