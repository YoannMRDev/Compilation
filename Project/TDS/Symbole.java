public class Symbole {
    private String type;  // "entier" ou "booleen"
    private boolean constant;

    public Symbole(String type, boolean constant) {
        this.type = type;
        this.constant = constant;
    }

    public String getType() {
        return type;
    }

    public boolean isConstant() {
        return constant;
    }
}