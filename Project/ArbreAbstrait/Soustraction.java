public class Soustraction extends Arithmetique {
    /**
     * Constructor
     */
    public Soustraction(Expression operandeGauche, Expression operandeDroite, String fl, int line, int col) {
        super(operandeGauche, operandeDroite, fl, line, col);
    }

    /**
     * Get the binary operator
     */
    public String operateur() {
        return "-";
    }

    /**
     * Accepts a AST visitor
     */
    Object accept(ASTVisitor visitor){
        return visitor.visit(this);
    }
}
