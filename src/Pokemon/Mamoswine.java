package Pokemon;

import Moves.*;
import ru.ifmo.se.pokemon.*;

public class Mamoswine extends Piloswine {
    public Mamoswine(String name, int level) {
        super(name, level);

        setStats(110, 130, 80, 70, 60, 80);

        setMove(
                new Swagger(),
                new Rest(),
                new IcyWind(),
                new IceFang()
        );
    }
}
