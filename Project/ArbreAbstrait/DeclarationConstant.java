public class DeclarationConstant extends Instruction {
    Idf indentifier;
    String type;
    Expression constantExpression;

    public DeclarationConstant(String Type, Idf identifier, Expression ConstantExpression, String fl, int line, int col) {
        super(fl, line, col);
        this.type = Type;
        this.indentifier = identifier;
        this.constantExpression = ConstantExpression;
    }

    public String getType() {
        return type;
    }

    public Idf getIdentifier() {
        return indentifier;
    }

    public Expression getConstantExpression() {
        return constantExpression;
    }

    @Override
    Object accept(ASTVisitor visitor) {
        return visitor.visit(this);
    }
}