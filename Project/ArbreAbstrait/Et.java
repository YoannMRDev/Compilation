public class Et extends Relation {

    public Et(Expression operandeGauche, Expression operandeDroite, String fl, int line, int col) {
        super(operandeGauche, operandeDroite, fl, line, col);
    }

    public String operateur() {
        return "et";
    }

    Object accept(ASTVisitor visitor){
        return visitor.visit(this);
    }
}
