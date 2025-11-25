/*
 * Base class that represent a binary arithmetique expression node inside the AST.
 */

public abstract class Arithmetique extends Binaire {
    /**
     * Constructor
     */
    public Arithmetique(Expression operandeGauche, Expression operandeDroite, String fl, int line, int col) {
        super(operandeGauche, operandeDroite, fl, line, col);
    }
}
