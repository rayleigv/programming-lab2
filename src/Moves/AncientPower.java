package Moves;

import ru.ifmo.se.pokemon.*;

public class AncientPower extends SpecialMove {
    public AncientPower() {
        super(Type.ROCK, 60, 100);
    }

    @Override
    protected void applySelfEffects(Pokemon p) {
        // 10% chance to increase all stats
        if (Math.random() <= 0.1) {
            Effect e = new Effect()
                    .stat(Stat.ATTACK, +1)
                    .stat(Stat.DEFENSE, +1)
                    .stat(Stat.SPECIAL_ATTACK, +1)
                    .stat(Stat.SPECIAL_DEFENSE, +1)
                    .stat(Stat.SPEED, +1);

            p.addEffect(e);
        }
    }

    @Override
    protected String describe() {
        return "uses Ancient Power";
    }
}
