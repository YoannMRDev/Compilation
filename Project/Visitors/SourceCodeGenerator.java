/*
 * Source code generator that walks the AST and generates code source from the AST
 */

import java.util.*;

// TODO: Décommentez / Adaptez au fur à mesure de la création de vos classes les parties correspondantes.
// HINT: Vous pouvez vous aider du code commenté afin d'identifier le contenu possible de vos classes.
public class SourceCodeGenerator implements ASTVisitor{

    /**
     * Generated code
     */
    private String code = "";
    /**
     * Depth level (tabulations)
     */
    private int level = 0;
    /**
     * If we are currently declaring function parameters
     */
    private boolean isParameterDeclaration = false;

    /**
     * Adds tabulation with current level
     */
    private void addTabulation(){
        addTabulation(level);
    }

    /**
     * Adds tabulation with spacified level
     */
    private void addTabulation(int level){
        for (int i = 0;i < level; i++)
            code += "    ";
    }

    public Object visit(Addition node){
        node.getGauche().accept(this);
        code += " + ";
        node.getDroite().accept(this);
        return null;
    }

    public Object visit(Affectation node){
        node.getDestination().accept(this);
        code += " = ";
        node.getSource().accept(this);
        code += ";";
        return null;
    }

    public Object visit(Bloc node){
        Instruction last = null;
        for (Instruction inst: node.getInstructions()){
            if (last instanceof Ecrire && inst instanceof Affectation) {
                code += "\n";
            }
            code += "\n";
            if (inst instanceof DeclarationVariable == false) {
                addTabulation();                
            }
            inst.accept(this);
            last = inst;
        }
        return null;
    }

    public Object visit(Chaine node){
        code += node.getValeur();
        return null;
    }

//    public Object visit(Condition node){
//        code += "si ";
//        node.getCondition().accept(this);
//        code += " alors";
//        level += 1;
//        node.getThenInstruction().accept(this);
//        if (node.hasElse()){
//            code += "\n";
//            addTabulation(level - 1);
//            code += "sinon";
//            node.getElseInstruction().accept(this);
//        }
//        level -= 1;
//        code += "\n";
//        addTabulation();
//        code += "finsi";
//        return null;
//    }
//
//    public Object visit(DeclarationConstant node){
//        Symbole sym = TDS.getInstance().identifier(new Entree(node.getIdentifier().getNom()));
//
//        code += sym + " ";
//        node.getIdentifier().accept(this);
//        code += " = ";
//        node.getConstantExpression().accept(this);
//        code += ";";
//        return null;
//    }

    public Object visit(DeclarationProgramme node){
        level += 1;

        code += "programme ";
        node.getIdentifier().accept(this);
        node.getDeclaration().accept(this);
        code += "\ndebutprg";
        node.getInstructions().accept(this);
        code += "\nfinprg";

        return null;
    }

    public Object visit(DeclarationVariable node) {    
        // On prend le type du premier identifiant (tous ont le même type)
        Symbole sym = TDS.getInstance().identifier(new Entree(node.getIdentifier(0).getNom()));
        code += sym + " ";
    
        // Parcours des identifiants
        for (int i = 0; i < node.lstIndentifier.size(); i++) {
            Idf idf = node.getIdentifier(i);
            idf.accept(this); // écrit le nom
    
            if (i < node.lstIndentifier.size() - 1) {
                code += ", "; // virgule entre identifiants
            }
        }
    
        code += ";"; // point-virgule final
        return null;
    }

    //    public Object visit(Diff node){
//        node.getGauche().accept(this);
//        code += " <> ";
//        node.getDroite().accept(this);
//        return null;
//    }
//
//    public Object visit(Division node){
//        node.getGauche().accept(this);
//        code += " / ";
//        node.getDroite().accept(this);
//        return null;
//    }
//

    public Object visit(Ecrire node){
        code += "ecrire ";
        node.getSource().accept(this);
        code += ";";
        return null;
    }

    public Object visit(Egal node){
        node.getGauche().accept(this);
        code += " == ";
        node.getDroite().accept(this);
        return null;
    }

//    public Object visit(Et node){
//        node.getGauche().accept(this);
//        code += " et ";
//        node.getDroite().accept(this);
//        return null;
//    }
//
    public Object visit(Faux node){
        code += "faux";
        return null;
    }

    public Object visit(Idf node){
        code += node.getNom();
        return null;
    }

//    public Object visit(InfEgal node){
//        node.getGauche().accept(this);
//        code += " <= ";
//        node.getDroite().accept(this);
//        return null;
//    }
//
//    public Object visit(Inferieur node){
//        node.getGauche().accept(this);
//        code += " < ";
//        node.getDroite().accept(this);
//        return null;
//    }
//
//    public Object visit(Lire node){
//        code += "lire ";
//        node.getDestination().accept(this);
//        code += ";";
//        return null;
//    }
//
    public Object visit(Moins node){
        code += "-";
        node.getOperand().accept(this);
        return null;
    }

    public Object visit(Nombre node){
        code += Integer.toString(node.getValeur());
        return null;
    }

//    public Object visit(Non node){
//        code += "non ";
//        node.getOperand().accept(this);
//        return null;
//    }
//
//    public Object visit(Ou node){
//        node.getGauche().accept(this);
//        code += " ou ";
//        node.getDroite().accept(this);
//        return null;
//    }
//
//    public Object visit(Parentheses node){
//        code += "(";
//        node.getExpression().accept(this);
//        code += ")";
//        return null;
//    }
//
//    public Object visit(Pour node){
//        code += "pour ";
//        node.getIteratorName().accept(this);
//        code += " allantde ";
//        node.getFrom().accept(this);
//        code += " a ";
//        node.getTo().accept(this);
//        code+= " faire";
//        level += 1;
//        node.getInstruction().accept(this);
//        level -= 1;
//        code += "\n";
//        addTabulation();
//        code += "finpour";
//        return null;
//    }
//
//    public Object visit(Produit node){
//        node.getGauche().accept(this);
//        code += " * ";
//        node.getDroite().accept(this);
//        return null;
//    }
//
//    public Object visit(Soustraction node){
//        node.getGauche().accept(this);
//        code += " - ";
//        node.getDroite().accept(this);
//        return null;
//    }
//
//    public Object visit(SupEgal node){
//        node.getGauche().accept(this);
//        code += " >= ";
//        node.getDroite().accept(this);
//        return null;
//    }
//
//    public Object visit(Superieur node){
//        node.getGauche().accept(this);
//        code += " > ";
//        node.getDroite().accept(this);
//        return null;
//    }
//
//    public Object visit(Tantque node){
//        code += "tantque ";
//        node.getCondition().accept(this);
//        code += " faire";
//        level += 1;
//        node.getInstruction().accept(this);
//        level -= 1;
//        code += "\n";
//        addTabulation();
//        code += "fintantque";
//        return null;
//    }
//
    public Object visit(Vrai node){
        code += "vrai";
        return null;
    }

    public String getCode(){
        return code;
    }
}
