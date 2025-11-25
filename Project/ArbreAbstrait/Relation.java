/*
 * Base class that represent a binary relational expression node inside the AST.
 */

public abstract class Relation extends Binaire {
    /**
     * Constructor
     */
    public Relation(Expression operandeGauche, Expression operandeDroite, String fl, int line, int col) {
        super(operandeGauche, operandeDroite, fl, line, col);
    }
}
