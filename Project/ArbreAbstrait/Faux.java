public class Faux extends Expression {
    public Faux(String fl, int line, int col) {
        super(fl, line, col);
    }

    @Override 
    Object accept(ASTVisitor v) { 
        return v.visit(this); 
    }
}