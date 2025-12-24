public abstract class Unaire extends Expression {

    protected Expression operand;

    public Unaire(Expression operand, String fl, int line, int col) {
        super(fl, line, col);
        this.operand = operand;
    }
    
    public Expression getOperand() {
        return this.operand;
    }

    public abstract String operateur();

    public String toString() {
        return this.operateur() + " " + this.operand;
    }
}
