public class Moins extends Unaire {

    public Moins(Expression operand, String fl, int line, int col) {
        super(operand, fl, line, col);
    }
    
    @Override
    public String operateur() {
        return "-";
    }

    @Override
    Object accept(ASTVisitor visitor) {
        return visitor.visit(this);
    }
    
}
