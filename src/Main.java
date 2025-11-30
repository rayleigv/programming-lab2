import ru.ifmo.se.pokemon.*;
import Pokemon.*;
import Moves.*;

public class Main {
    public static void main(String[] args) {
        Battle b = new Battle();

        // team 1 (ally)
        Pokemon d = new Diancie("Diancie", 50);
        Pokemon sa = new Salandit("Salandit", 20);
        Pokemon sw = new Swinub("Swinub", 15);

        // team 2 (enemy/foe)
        Pokemon sz = new Salazzle("Salazzle", 40);
        Pokemon pi = new Piloswine("Piloswine", 30);
        Pokemon ma = new Mamoswine("Mamoswine", 45);

        b.addAlly(d);
        b.addAlly(sa);
        b.addAlly(sw);

        b.addFoe(sz);
        b.addFoe(pi);
        b.addFoe(ma);

        b.go();
    }
}
