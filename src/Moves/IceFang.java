package Moves;

import ru.ifmo.se.pokemon.*;

public class IceFang extends PhysicalMove {
    public IceFang() {
        super(Type.ICE, 65, 95);
    }

    @Override
    protected void applyOppEffects(Pokemon p) {
       // 10% chance to freeze
        if (Math.random() <= 0.10) {
            Effect.freeze(p);
        }

        // 10% chance to flinch
        if (Math.random() <= 0.10) {
            Effect.flinch(p);
        }
    }
    

    @Override
    protected String describe() {
        return "uses Ice Fang";
    }
}