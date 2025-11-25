/*
 * Base class that represent a binary expression node inside the AST.
 */

public abstract class Binaire extends Expression {
    /**
     * The expression at its left
     */
    protected Expression operandeGauche;
    /**
     * The expression at its right
     */
    protected Expression operandeDroite;

    /**
     * Constructor
     */
    public Binaire(Expression operandeGauche, Expression operandeDroite, String fl, int line, int col) {
        super(fl, line, col);

        this.operandeGauche = operandeGauche;
        this.operandeDroite = operandeDroite;
    }

    /**
     * Get the left expression
     */
    public Expression getGauche() {
        return this.operandeGauche;
    }
    /**
     * Get the right expression
     */
    public Expression getDroite() {
        return this.operandeDroite;
    }
    /**
     * Get the binary operator.
     * Must be implemented by the child class.
     */
    public abstract String operateur();

    /**
     * Transform this node into a visualisable string
     */
    public String toString() {
        return this.operandeGauche + " " + this.operateur() + " " + this.operandeDroite;
    }
}
