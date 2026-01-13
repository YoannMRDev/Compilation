public class Tantque extends Instruction {
    private Expression condition;
    private Instruction instruction;

    public Tantque(Expression condition, Instruction instruction, String fl, int line, int col) {
        super(fl, line, col);
        this.condition = condition;
        this.instruction = instruction;
    }

    public Expression getCondition() {
        return condition;
    }

    public Instruction getInstruction() {
        return instruction;
    }
    
    @Override
    Object accept(ASTVisitor visitor) {
        return visitor.visit(this);
    }
}
