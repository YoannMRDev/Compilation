public class Lire extends Instruction {
    private Idf destination;

    public Lire (Idf dest, String fl, int line, int col) {
        super(fl, line, col);
        this.destination = dest;
    }

    public Idf getDestination() {
        return destination;
    }
    
    @Override
    Object accept(ASTVisitor visitor){
        return visitor.visit(this);
    }
}