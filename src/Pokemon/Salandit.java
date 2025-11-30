package Pokemon;

import Moves.*;
import ru.ifmo.se.pokemon.*;

public class Salandit extends Pokemon {
    public Salandit(String name, int level) {
        super(name, level);

        setType(Type.POISON, Type.FIRE);
        setStats(48, 44, 40, 71, 40, 77);

        setMove(
                new Swagger(),
                new DragonPulse(),
                new FireBlast()
        );
    }

}
