public class Parentheses extends Expression {

    private Expression expr;

    public Parentheses(Expression expr, String fl, int line, int col) {
        super(fl, line, col);
        this.expr = expr;
    }

    public Expression getExpression() {
        return this.expr;
    }

    @Override
    Object accept(ASTVisitor visitor) {
        return visitor.visit(this);
    }   
}
