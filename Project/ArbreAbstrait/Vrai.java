public class Vrai extends Expression {
    public Vrai(String fl, int line, int col) {
        super(fl, line, col);
    }

    @Override 
    Object accept(ASTVisitor v) { 
        return v.visit(this); 
    }
}