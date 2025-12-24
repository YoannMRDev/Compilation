// Classe de la table des symboles

import java.util.HashMap;
import java.util.Map;

public class TDS {
    private static TDS instance = null;
    private Map<Entree, Symbole> table;

    public TDS() {
        table = new HashMap<>();
    }

    public static TDS getInstance() {
        if (instance == null) {
            instance = new TDS();
        }
        return instance;
    }

    public void ajouter(Entree entree, Symbole s) {
        table.put(entree, s);
    }

    public Symbole identifier(Entree entree) {
        return table.get(entree);
    }
}
