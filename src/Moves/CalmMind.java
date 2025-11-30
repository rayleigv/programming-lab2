package Moves;

import ru.ifmo.se.pokemon.*;

public class CalmMind extends StatusMove {
    public CalmMind() {
        super(Type.PSYCHIC, 0, 0); 
    }

    @Override
    protected void applySelfEffects(Pokemon p) {
        //raises the user's spec Attack n spec Defense by one stage each
        Effect e = new Effect()
                .stat(Stat.SPECIAL_ATTACK, +1)
                .stat(Stat.SPECIAL_DEFENSE, +1);
        p.addEffect(e);
    }

    @Override
    protected String describe() {
        return "uses Calm Mind";
    }
}
