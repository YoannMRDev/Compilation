/*
 * Generates the Jasmin byte code from an AST instance
 */

import java.util.*;

// TODO: A vous de jouer...
// Voir la documentation : GenCod.pdf
public class ByteCodeGenerator implements ASTVisitor{

    private String bytecode = "";

    private int getTDSIndex(Idf node){
        List<Entree> keyList = new ArrayList<>(TDS.getInstance().getKeySet());
        for (int i = 0; i < keyList.size(); i++) {
            if (keyList.get(i).equals(new Entree(node.getNom()))) {
                return i;
            }
        }
        return -1;
    }

    public Object visit(Addition node) { 
        node.getGauche().accept(this);
        node.getDroite().accept(this);
        bytecode += "iadd\n";
        return null; 
    }

    public Object visit(Affectation node) {
        if (node.getDestination() instanceof Idf) {
            Idf dest = (Idf)node.destination;
            int index = getTDSIndex(dest);
        
            if (node.getSource() instanceof Nombre) {
                Nombre n = (Nombre) node.getSource();
                bytecode += "ldc " + n.getValeur() + "\n";
            } else if (node.getSource() instanceof Moins) {
                Moins m = (Moins) node.getSource();
                if (m.getOperand() instanceof Nombre) {
                    Nombre n = (Nombre) m.getOperand();
                    bytecode += "ldc " + n.getValeur() + "\n";
                    bytecode += "ineg\n";
                }
            } else if (node.getSource() instanceof Vrai) {
                bytecode += "ldc 1\n";
            } else if (node.getSource() instanceof Faux) {
                bytecode += "ldc 0\n";
            } else if (node.getSource() instanceof Idf) {
                int srcIndex = getTDSIndex((Idf)node.getSource());
                bytecode += "iload " + srcIndex + "\n";
            } else if (node.getSource() instanceof Addition
                       || node.getSource() instanceof Soustraction
                       || node.getSource() instanceof Produit
                       || node.getSource() instanceof Division
                       || node.getSource() instanceof Parentheses) {
                node.getSource().accept(this);
            }

            bytecode += "istore " + index + "\n";
        }
        return null;
    }
        
    public Object visit(Bloc node) { 
        for (Instruction inst : node.getInstructions()) {
            inst.accept(this);
        }
        return null; 
    }

    public Object visit(Chaine node) { 
        return null; 
    }

    public Object visit(Condition node) { return null; }

//    public Object visit(DeclarationConstant node) { return null; }

    public Object visit(DeclarationProgramme node) { 
        bytecode += ".class public Program\n";
        bytecode += ".super java/lang/Object\n";
        bytecode += ".method public static main([Ljava/lang/String;)V\n";
        bytecode += ".limit stack 20000\n";
        bytecode += ".limit locals " + (TDS.getInstance().getSize() + 1) + "\n";

        // Visite des déclarations
        node.getDeclaration().accept(this);
        // Visite des instructions
        node.getInstructions().accept(this);

        bytecode += "exit_label:\n";
        bytecode += "return\n";
        bytecode += ".end method\n";
        return null; 
    }

    public Object visit(DeclarationVariable node) {
        for (int i = 0; i < node.lstIndentifier.size(); i++) {
            Idf idf = node.lstIndentifier.get(i);
    
            // Récupère l'index dans la TDS
            int index = getTDSIndex(idf);
    
            Symbole sym = TDS.getInstance().identifier(new Entree(idf.getNom()));
            String type = sym.getType().equals("entier") ? "I" : "Z";
    
            bytecode += ".var " + index + " is " + idf.getNom() + " " + type + "\n";
            bytecode += "ldc 0\n";
            bytecode += "istore " + index + "\n";
        }
        return null;
    }

    public Object visit(Diff node) { return null; }

    public Object visit(Division node) { 
        node.getGauche().accept(this);
        node.getDroite().accept(this);
        bytecode += "idiv\n";
        return null; 
    }

    private int nextLabelIndex = 0; // ajoute ça en haut de la classe

    public Object visit(Ecrire node) {
        bytecode += "getstatic java/lang/System/out Ljava/io/PrintStream;\n";
    
        if (node.getSource() instanceof Idf) {
            Idf idf = (Idf) node.getSource();
            Symbole sym = TDS.getInstance().identifier(new Entree(idf.getNom()));
            int index = getTDSIndex(idf);
    
            if (sym.getType().equals("entier")) {
                bytecode += "iload " + index + "\n";
                bytecode += "invokevirtual java/io/PrintStream/println(I)V\n";
            } else if (sym.getType().equals("booleen")) {
                String labelTrue = "label_" + nextLabelIndex;
                String labelEnd = "label_" + (nextLabelIndex+1);
                nextLabelIndex += 2;
    
                bytecode += "iload " + index + "\n";
                bytecode += "ifeq " + labelTrue + "\n";
                bytecode += "ldc \"vrai\"\n";
                bytecode += "goto " + labelEnd + "\n";
                bytecode += labelTrue + ":\n";
                bytecode += "ldc \"faux\"\n";
                bytecode += labelEnd + ":\n";
                bytecode += "invokevirtual java/io/PrintStream/println(Ljava/lang/String;)V\n";
            }
        } else if (node.getSource() instanceof Vrai) {
            bytecode += "ldc \"vrai\"\n";
            bytecode += "invokevirtual java/io/PrintStream/println(Ljava/lang/String;)V\n";
        } else if (node.getSource() instanceof Faux) {
            bytecode += "ldc \"faux\"\n";
            bytecode += "invokevirtual java/io/PrintStream/println(Ljava/lang/String;)V\n";
        } else if (node.getSource() instanceof Nombre) {
            Nombre n = (Nombre) node.getSource();
            bytecode += "ldc " + n.getValeur() + "\n";
            bytecode += "invokevirtual java/io/PrintStream/println(I)V\n";
        } else if (node.getSource() instanceof Chaine) {
            Chaine s = (Chaine) node.getSource();
            bytecode += "ldc " + s.getValeur() + "\n";
            bytecode += "invokevirtual java/io/PrintStream/println(Ljava/lang/String;)V\n";
        } else if (node.getSource() instanceof Expression) {
            // On visite l'expression : elle laisse son résultat sur la pile
            node.getSource().accept(this);
            bytecode += "invokevirtual java/io/PrintStream/println(I)V\n";
        }
    
        return null;
    }
        
    public Object visit(Egal node) { return null; }

    public Object visit(Et node) { return null; }

    public Object visit(Faux node) { return null; }

    public Object visit(Idf node) {
        int index = getTDSIndex(node);
    
        if (index == -1) {
            throw new RuntimeException("Variable non déclarée : " + node.getNom());
        }
    
        bytecode += "iload " + index + "\n";
        return null;
    }
    public Object visit(InfEgal node) { return null; }

    public Object visit(Inferieur node) { return null; }

//    public Object visit(Lire node) { return null; }

    public Object visit(Moins node) { 
        node.getOperand().accept(this);
        bytecode += "ineg\n";
        return null; 
    }

    public Object visit(Nombre node) { 
        bytecode += "ldc " + node.getValeur() + "\n";
        return null; 
    }

    public Object visit(Non node) { return null; }

    public Object visit(Ou node) { return null; }

    public Object visit(Parentheses node) { 
        node.getExpression().accept(this);    
        return null; 
    }

//    public Object visit(Pour node) { return null; }

    public Object visit(Produit node) { 
        node.getGauche().accept(this);
        node.getDroite().accept(this);
        bytecode += "imul\n";
        return null; 
    }

//    public Object visit(Relation node) { return null; }

    public Object visit(Soustraction node) { 
        node.getGauche().accept(this);
        node.getDroite().accept(this);
        bytecode += "isub\n";
        return null; 
    }

    public Object visit(SupEgal node) { return null; }

    public Object visit(Superieur node) { return null; }

//    public Object visit(Tantque node) { return null; }

    public Object visit(Unaire node) { return null; }

    public Object visit(Vrai node) { return null; }

    public String getByteCode(){
        return bytecode;
    }
}
