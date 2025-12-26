// Classe de la table des symboles

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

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

    public Set<Entree> getKeySet() {
        return table.keySet();
    }

    public void ajouter(Entree entree, Symbole s) {
        table.put(entree, s);
    }

    public Symbole identifier(Entree entree) {
        return table.get(entree);
    }

    public int getSize() {
        return table.size();
    }
}
