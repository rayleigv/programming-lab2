package Pokemon;

import Moves.*;
import ru.ifmo.se.pokemon.*;

public class Salazzle extends Salandit {
    public Salazzle(String name, int level) {
        super(name, level);
        setType(Type.POISON, Type.FIRE);
        setStats(68, 64, 60, 111, 60, 117);

        setMove(
                new Swagger(),
                new DragonPulse(),
                new FireBlast(),
                new Pound() 
        );
    }

}
