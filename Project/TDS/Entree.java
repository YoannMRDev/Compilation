public class Entree {
    private String nom;

    public Entree(String nom) {
        this.nom = nom;
    }

    public String getNom() {
        return this.nom;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Entree)) return false;
        Entree e = (Entree) o;
        return nom.equals(e.nom);
    }

    @Override
    public int hashCode() {
        return nom.hashCode();
    }
}
