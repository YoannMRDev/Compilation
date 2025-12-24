public class Ecrire extends Instruction {
    private Expression expre;

    public Ecrire(Expression expression, String fl, int line, int col) {
        super(fl, line, col);
        this.expre = expression;
    }

    public Expression getSource() {
        return expre;
    }
    
    @Override
    Object accept(ASTVisitor visitor) {
        return visitor.visit(this);
    }
}
