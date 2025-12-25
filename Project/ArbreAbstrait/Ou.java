public class Ou extends Relation {

    public Ou(Expression operandeGauche, Expression operandeDroite, String fl, int line, int col) {
        super(operandeGauche, operandeDroite, fl, line, col);
    }

    public String operateur() {
        return "ou";
    }

    Object accept(ASTVisitor visitor){
        return visitor.visit(this);
    }
}
