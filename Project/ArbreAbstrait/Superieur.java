public class Superieur extends Relation {

    public Superieur(Expression operandeGauche, Expression operandeDroite, String fl, int line, int col) {
        super(operandeGauche, operandeDroite, fl, line, col);
    }

    public String operateur() {
        return ">";
    }

    Object accept(ASTVisitor visitor){
        return visitor.visit(this);
    }
}
