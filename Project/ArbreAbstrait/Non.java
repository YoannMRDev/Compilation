public class Non extends Expression {

    private Expression oper;

    public Non(Expression oper, String fl, int line, int col) {
        super(fl, line, col);
        this.oper = oper;
    }

    public Expression getOperand() { 
        return oper; 
    }

    Object accept(ASTVisitor visitor) { return visitor.visit(this); }
}
