package Moves;

import ru.ifmo.se.pokemon.*;

public class IcyWind extends SpecialMove {
    public IcyWind() {
        super(Type.ICE, 55, 95);
    }

    @Override
    protected void applyOppEffects(Pokemon p) {
        // lowers the target's Speed by one stage
            Effect e = new Effect()
                    .stat(Stat.SPEED, -1);

            p.addEffect(e);
        }
    

    @Override
    protected String describe() {
        return "uses Icy Wind";
    }
}