public class Condition extends Instruction {
    private Expression condition;
    private Instruction thenInstruction;
    private Instruction elseInstruction;

    public Condition(Expression condition, Instruction theInstruction, Instruction elseInstruction, String fl, int line, int col) {
        super(fl, line, col);
        this.condition = condition;
        this.thenInstruction = theInstruction;
        this.elseInstruction = elseInstruction;
    }

    public Expression getCondition() {
        return condition;
    }

    public Instruction getThenInstruction() {
        return thenInstruction;
    }

    public Instruction getElseInstruction() {
        return elseInstruction;
    }

    public boolean hasElse() {
        return elseInstruction != null;
    }
    
    @Override
    Object accept(ASTVisitor visitor) {
        return visitor.visit(this);
    }
    
}
