/*
 * Generates the Jasmin byte code from an AST instance
 */

import java.util.*;

// TODO: A vous de jouer...
// Voir la documentation : GenCod.pdf
public class ByteCodeGenerator implements ASTVisitor{

    private String bytecode = "";
    private int nextLabelIndex = 0;

    private int getTDSIndex(Idf node){
        List<Entree> keyList = new ArrayList<>(TDS.getInstance().getKeySet());
        for (int i = 0; i < keyList.size(); i++) {
            if (keyList.get(i).equals(new Entree(node.getNom()))) {
                return i;
            }
        }
        return -1;
    }

    private void gestionEtOu(Binaire node) {
        // Générer le code pour l'opérande gauche
        bytecode += generateOperand(node.getGauche());
    
        // Générer le code pour l'opérande droite
        bytecode += generateOperand(node.getDroite());

        if (node instanceof Et) {
            bytecode += "iand\n";            
        } else if (node instanceof Ou) {
            bytecode += "ior\n"; 
        }
        String labelTrue = "label_" + nextLabelIndex;
        String labelEnd = "label_" + (nextLabelIndex+1);
        nextLabelIndex += 2;
    
        bytecode += "ifeq " + labelTrue + "\n";
        bytecode += "ldc \"vrai\"\n";
        bytecode += "goto " + labelEnd + "\n";
        bytecode += labelTrue + ":\n";
        bytecode += "ldc \"faux\"\n";
        bytecode += labelEnd + ":\n";

    }

    private void gestionComparaison(Binaire node, boolean display) {
        // Générer le code pour l'opérande gauche
        bytecode += generateOperand(node.getGauche());
    
        // Générer le code pour l'opérande droite
        bytecode += generateOperand(node.getDroite());
    
        // Labels pour la comparaison
        String labelEq = "label_" + nextLabelIndex;
        String labelEnd = "label_" + (nextLabelIndex + 1);
        nextLabelIndex += 2;
    
        String compare = "";
        if (node instanceof Egal) compare = "if_icmpeq";
        else if (node instanceof Diff) compare = "if_icmpne";
        else if (node instanceof SupEgal) compare = "if_icmpge";
        else if (node instanceof Superieur) compare = "if_icmpgt";
        else if (node instanceof Inferieur) compare = "if_icmplt";
        else if (node instanceof InfEgal) compare = "if_icmple";
    
        bytecode += compare + " " + labelEq + "\n";
        bytecode += "iconst_0\n";
        bytecode += "goto " + labelEnd + "\n";
        bytecode += labelEq + ":\n";
        bytecode += "iconst_1\n";
        bytecode += labelEnd + ":\n";
    
        // Labels pour l'affichage "vrai"/"faux" 
        if (display) {
            String labelTrue = "label_" + nextLabelIndex;
            String labelFinish = "label_" + (nextLabelIndex + 1);
            nextLabelIndex += 2;
            bytecode += "ifeq " + labelTrue + "\n";
            bytecode += "ldc \"vrai\"\n";
            bytecode += "goto " + labelFinish + "\n";
            bytecode += labelTrue + ":\n";
            bytecode += "ldc \"faux\"\n";
            bytecode += labelFinish + ":\n";    
        }
    }
    
    private String generateOperand(Expression node) {
        String code = "";
        if (node instanceof Vrai) code += "ldc 1\n";
        else if (node instanceof Faux) code += "ldc 0\n";
        else if (node instanceof Idf) {
            int index = getTDSIndex((Idf) node);
            code += "iload " + index + "\n";
        }
        else if (node instanceof Nombre) {
            Nombre n = (Nombre) node;
            code += "ldc " + n.getValeur() + "\n";
        }
        else if (node instanceof Moins) {
            Moins m = (Moins) node;
            code += generateOperand(m.getOperand()); // récursif pour l'opérande du moins
            code += "ineg\n";
        } else if (node instanceof Non) {
            Non n = (Non) node;
            code += generateOperand(n.getOperand()); // récursif pour l'opérande du non
            String labelTrue = "label_" + nextLabelIndex;
            String labelFinish = "label_" + (nextLabelIndex + 1);
            nextLabelIndex += 2;
            code += "ifeq " + labelTrue + "\n";
            code += "iconst_0\n";
            code += "goto " + labelFinish + "\n";
            code += labelTrue + ":\n";
            code += "iconst_1\n";
            code += labelFinish + ":\n";
        }
        return code;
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

    public Object visit(Condition node) {
        Expression cond = node.getCondition();
        if (cond instanceof Egal || cond instanceof Diff ||
            cond instanceof SupEgal || cond instanceof Superieur ||
            cond instanceof Inferieur || cond instanceof InfEgal) {
            gestionComparaison((Binaire)cond, false);
        } 
        else {
            bytecode += generateOperand(cond);
        }
    
        String labelTrue = "label_" + nextLabelIndex;
        String labelFinish = "label_" + (nextLabelIndex+1);
        nextLabelIndex += 2;
    
        bytecode += "ifeq " + labelTrue + "\n";
        node.getThenInstruction().accept(this);
        bytecode += "goto " + labelFinish + "\n";
        bytecode += labelTrue + ":\n";
    
        if (node.hasElse())
            node.getElseInstruction().accept(this);
    
        bytecode += labelFinish + ":\n";
    
        return null;
    }
    

    public Object visit(DeclarationConstant node) {
        Idf id = node.getIdentifier();
        int TDSIndex = getTDSIndex(id);
        bytecode += ".var " + TDSIndex + " is " + id.getNom();
        if (node.getType() == "entier") {
            bytecode += " I\n";
        } else {
            bytecode += " Z\n";
        }
        bytecode += generateOperand(node.getConstantExpression());
        bytecode += "istore " + TDSIndex + "\n";
        return null;
    }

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

    public Object visit(Diff node) {
        gestionComparaison(node, true);
        return null;
    }
    
    public Object visit(Division node) { 
        node.getGauche().accept(this);
        node.getDroite().accept(this);
        bytecode += "idiv\n";
        return null; 
    }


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
        } else if (node.getSource() instanceof Addition
                || node.getSource() instanceof Soustraction
                || node.getSource() instanceof Produit
                || node.getSource() instanceof Division
                || node.getSource() instanceof Parentheses
                || node.getSource() instanceof Moins) {
            node.getSource().accept(this);
            bytecode += "invokevirtual java/io/PrintStream/println(I)V\n";
        } else {
            node.getSource().accept(this);
            bytecode += "invokevirtual java/io/PrintStream/println(Ljava/lang/String;)V\n";
        }
    
        return null;
    }

    public Object visit(Egal node) {
        gestionComparaison(node, true);
        return null;
    }
    
    public Object visit(Et node) {
        gestionEtOu(node);
        return null;
    }

    public Object visit(Faux node) { return null; }

    public Object visit(Idf node) {
        int index = getTDSIndex(node);
    
        if (index == -1) {
            throw new RuntimeException("Variable non déclarée : " + node.getNom());
        }
    
        bytecode += "iload " + index + "\n";
        return null;
    }

    public Object visit(InfEgal node) {
        gestionComparaison(node, true);
        return null;
    }

    public Object visit(Inferieur node) {
        gestionComparaison(node, true);
        return null;
    }

    public Object visit(Lire node) {
        bytecode += "new java/util/Scanner\n";
        bytecode += "dup\n";
        bytecode += "getstatic java/lang/System/in Ljava/io/InputStream;\n";
        bytecode += "invokespecial java/util/Scanner/<init>(Ljava/io/InputStream;)V\n";
        bytecode += "invokevirtual java/util/Scanner/nextInt()I\n";
        bytecode += "istore " + getTDSIndex(node.getDestination()) + "\n";
        return null;
    }

    public Object visit(Moins node) { 
        node.getOperand().accept(this);
        bytecode += "ineg\n";
        return null; 
    }

    public Object visit(Nombre node) { 
        bytecode += "ldc " + node.getValeur() + "\n";
        return null; 
    }

    public Object visit(Non node) {
        bytecode += generateOperand(node.getOperand());
        String labelEq = "label_" + nextLabelIndex;
        String labelEnd = "label_" + (nextLabelIndex + 1);
        nextLabelIndex += 2;

        bytecode += "ifeq " + labelEq + "\n";
        bytecode += "iconst_0\n";
        bytecode += "goto " + labelEnd + "\n";
        bytecode += labelEq + ":\n";
        bytecode += "iconst_1\n";
        bytecode += labelEnd + ":\n";
    
        // Labels pour l'affichage "vrai"/"faux"
        String labelTrue = "label_" + nextLabelIndex;
        String labelFinish = "label_" + (nextLabelIndex + 1);
        nextLabelIndex += 2;
    
        bytecode += "ifeq " + labelTrue + "\n";
        bytecode += "ldc \"vrai\"\n";
        bytecode += "goto " + labelFinish + "\n";
        bytecode += labelTrue + ":\n";
        bytecode += "ldc \"faux\"\n";
        bytecode += labelFinish + ":\n";

        return null;
    }

    public Object visit(Ou node) { 
        gestionEtOu(node);
        return null;
    }

    public Object visit(Parentheses node) { 
        node.getExpression().accept(this);    
        return null; 
    }

    public Object visit(Pour node) {
        node.getInit().accept(this);
        String labelTest = "label_" + nextLabelIndex;
        String labelFinish = "label_" + (nextLabelIndex+1);
        nextLabelIndex += 2;

        bytecode += labelTest + ":\n";

        bytecode += generateOperand(node.getTo());
        bytecode += generateOperand(node.getIteratorName());
    
        bytecode += "if_icmplt " + labelFinish +"\n";

        node.getInstruction().accept(this);


        bytecode += generateOperand(node.getIteratorName());
        bytecode += "ldc 1\n";
        bytecode += "iadd\n";
        bytecode += "istore " + getTDSIndex(node.getIteratorName()) + "\n";


        bytecode += "goto " + labelTest + "\n";
        bytecode += labelFinish + ":\n";
        
        return null;
    }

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

    public Object visit(SupEgal node) {
        gestionComparaison(node, true);
        return null;
    }

    public Object visit(Superieur node) {
        gestionComparaison(node, true);
        return null;
    }
    
    public Object visit(Tantque node) {
        String labelTest = "label_" + nextLabelIndex;
        String labelFinish = "label_" + (nextLabelIndex+1);
        nextLabelIndex += 2;

        Expression cond = node.getCondition();

        bytecode += labelTest + ":\n";
        if (cond instanceof Egal || cond instanceof Diff ||
            cond instanceof SupEgal || cond instanceof Superieur ||
            cond instanceof Inferieur || cond instanceof InfEgal) {
            gestionComparaison((Binaire)cond, false);
        } 
        else {
            bytecode += generateOperand(cond);
        }

    
        bytecode += "ifeq " + labelFinish + "\n";
        node.getInstruction().accept(this);
        bytecode += "goto " + labelTest + "\n";
        bytecode += labelFinish + ":\n";

        return null;
    }

    public Object visit(Unaire node) { return null; }

    public Object visit(Vrai node) { return null; }

    public String getByteCode(){
        return bytecode;
    }
}
