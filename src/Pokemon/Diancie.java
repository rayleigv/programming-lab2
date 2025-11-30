package Pokemon;

import Moves.*;
import ru.ifmo.se.pokemon.*;

public class Diancie extends Pokemon {
    public Diancie(String name, int level) {
        super(name, level);

        setType(Type.ROCK, Type.FAIRY);
        // HP, Atk, Def, SpAtk, SpDef, Speed
        setStats(50, 100, 150, 100, 150, 50);

        setMove(
                new AncientPower(),
                new CalmMind(),
                new Psychic(),
                new RockSlide()
        );
    }
}
