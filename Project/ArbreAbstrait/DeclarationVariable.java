import java.util.ArrayList;

public class DeclarationVariable extends Instruction {
    ArrayList<Idf> lstIndentifier;

    public DeclarationVariable(ArrayList<Idf> identifier, String fl, int line, int col) {
        super(fl, line, col);
        this.lstIndentifier = identifier;
    }

    public Idf getIdentifier(int i) {
        return lstIndentifier.get(i);
    }

    @Override
    Object accept(ASTVisitor visitor) {
        return visitor.visit(this);
    }
}
