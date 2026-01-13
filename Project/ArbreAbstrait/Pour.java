public class Pour extends Instruction {
    private Idf iteratorName;
    private Expression from;
    private Expression to;
    private Instruction instruction;

    private Affectation init;
    // private Inferieur inf;

    public Pour(Idf IteratorName, Expression From, Expression To, Instruction Instruction, String fl, int line, int col) {
        super(fl, line, col);
        this.iteratorName = IteratorName;
        this.from = From;
        this.to = To;
        this.instruction = Instruction;

        this.init = new Affectation(iteratorName, from, fl, line, col + 5);
        // this.inf = new Inferieur(to, iteratorName, fl, line, col + 16);
    }

    public Idf getIteratorName () {
        return iteratorName;
    }
    
    public Expression getFrom() {
        return from;
    }

    public Expression getTo() {
        return to;
    }

    public Instruction getInstruction() {
        return instruction;
    }

    public Affectation getInit() {
        return init;
    }

    // public Inferieur getInf() {
    //     return inf;
    // }
    
    @Override
    Object accept(ASTVisitor visitor) {
        return visitor.visit(this);
    }
}
