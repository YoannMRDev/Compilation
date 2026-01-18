/*
 * Semantic analyser that walks the AST.
 * Check for scope and type compatibility.
 */

// TODO: A vous de jouer...
// L'analyse sémantique dans notre projet (dans un vrai langage c'est plus conséquent) consiste à tester les choses suivantes :
// 1. Lors de l'utilisation d'une variable (ou de son affectation), vérifiez son existence (HINT: la TDS peut être utile...)
// 2. Vérification de la concordance des types (on affecte pas un boolean à un int, on additionne pas un boolean avec un int, on attend un boolean dans le test d'un if et pas autre chose, etc.)
// 3. Vérifiez qu'il n'y a pas de modification de la valeur des constantes
public class SemanticAnalyzer implements ASTVisitor {

    private String getType(Expression exp) {
        if (exp instanceof Nombre) {
            return "entier";
        }
            
        if (exp instanceof Vrai || exp instanceof Faux) {
            return "booleen";
        }
        
        if (exp instanceof Chaine) {
            return "chaine";
        }

        if (exp instanceof Idf) {
            Symbole sym = TDS.getInstance().identifier(new Entree(((Idf)exp).getNom()));
            if (sym == null) {
                throw new RuntimeException("Erreur : variable non déclarée : " + ((Idf)exp).getNom());
            }
            return sym.getType();
        }

        if (exp instanceof Addition || exp instanceof Soustraction || exp instanceof Produit  || exp instanceof Division) {
            return "entier";
        }

        if (exp instanceof Egal || exp instanceof Diff ||
                exp instanceof Inferieur || exp instanceof InfEgal ||
                exp instanceof Superieur || exp instanceof SupEgal ||
                exp instanceof Et || exp instanceof Ou ||
                exp instanceof Non) {
            return "booleen";
        }

        if (exp instanceof Parentheses) {
            return getType(((Parentheses)exp).getExpression());
        }

        if (exp instanceof Moins) {
            return getType(((Moins)exp).getOperand());
        }

        throw new RuntimeException("Type inconnu pour " + exp.getClass());
    }

    private void checkArithmetic(Binaire node) {
        node.getGauche().accept(this);
        node.getDroite().accept(this);

        String type1 = getType(node.getGauche());
        String type2 = getType(node.getDroite());

        if (!type1.equals("entier") || !type2.equals("entier")) {
            throw new RuntimeException("Erreur : opération arithmétique entre types non entiers.");
        }
    }

    private void checkBooleanBinary(Binaire node) {
        node.getGauche().accept(this);
        node.getDroite().accept(this);

        String type1 = getType(node.getGauche());
        String type2 = getType(node.getDroite());

        if (!type1.equals("booleen") || !type2.equals("booleen"))
            throw new RuntimeException("Erreur : opération logique entre valeurs non booléennes.");
    }

    private void checkComparison(Binaire node) {
        node.getGauche().accept(this);
        node.getDroite().accept(this);

        String type1 = getType(node.getGauche());
        String type2 = getType(node.getDroite());

        if (!type1.equals(type2)) {
            throw new RuntimeException("Erreur : comparaison impossible entre " + type1 + " et " + type2);
        }
    }

    public Object visit(Addition node) { 
        checkArithmetic(node);
        return null; 
    }

    public Object visit(Affectation node) {
        node.getDestination().accept(this);
        node.getSource().accept(this);
        if (!(node.getDestination() instanceof Idf)) {
            throw new RuntimeException("Erreur : impossible de affécter autre chose qu'un identifiant");
        }
        String id = ((Idf)node.getDestination()).getNom();

        Entree entry = new Entree(id);
        Symbole sym = TDS.getInstance().identifier(entry);
        if (sym == null) {
            throw new RuntimeException("Erreur : variable non déclarée : " + id);
        }

        if (sym.isConstant()) {
            throw new RuntimeException("Erreur : impossible de modifier la constante " + id);
        }

        String t1 = sym.getType();
        String t2 = getType(node.getSource());

        if (!t1.equals(t2)) {
            throw new RuntimeException("Erreur : affectation incompatible : " + id + " est de type " + t1 + " mais reçoit " + t2);
        }
        return null;
    }

    public Object visit(Bloc node) { 
        for (Instruction inst : node.getInstructions()) {
            inst.accept(this);
        }
        return null;
    }

    public Object visit(Chaine node) { return null; }

    public Object visit(Condition node) {
        node.getCondition().accept(this);
        
        String condType = getType(node.getCondition());
        if (!condType.equals("booleen")) {
            throw new RuntimeException("Erreur : la condition du si doit être booléenne, trouvé : " + condType);
        }
    
        node.getThenInstruction().accept(this);

        if (node.hasElse()) {
            node.getElseInstruction().accept(this);
        }
        return null; 
    }

    public Object visit(DeclarationConstant node) {
        Expression expr = node.getConstantExpression();
        
        expr.accept(this);
    
        String typeExpr = getType(expr);
        String typeConst = node.getType();
    
        if (!typeConst.equals(typeExpr)) {
            throw new RuntimeException("Erreur : problème de type dans la déclaration de la constante");
        }
        return null; 
    }

    public Object visit(DeclarationProgramme node) { 
        node.getDeclaration().accept(this);
        node.getInstructions().accept(this);
        return null;
    }

    public Object visit(DeclarationVariable node) {
        for (int i = 0; i < node.lstIndentifier.size(); i++) {
            node.getIdentifier(i).accept(this);
        }
        return null; 
    }

    public Object visit(Diff node) {
        checkComparison(node);
        return null; 
    }

    public Object visit(Division node) { 
        checkArithmetic(node);
        return null; 
    }

    public Object visit(Ecrire node) { 
        node.getSource().accept(this);
        return null;
    }

    public Object visit(Egal node) { 
        checkComparison(node);
        return null; 
    }

    public Object visit(Et node) {
        checkBooleanBinary(node);
        return null; 
    }

    public Object visit(Faux node) { return null; }

    public Object visit(Idf node) {
        Entree entry = new Entree(node.getNom());
        if (TDS.getInstance().identifier(entry) == null) {
            throw new RuntimeException("Erreur : variable non déclarée : " + node.getNom());
        }
        return null;
    }

    public Object visit(InfEgal node) {
        checkComparison(node);
        return null; 
    }

    public Object visit(Inferieur node) { 
        checkComparison(node);
        return null; 
    }

    public Object visit(Lire node) { 
        Idf id = node.getDestination();

        Symbole sym = TDS.getInstance().identifier(new Entree(id.getNom()));
        if (sym == null) {
            throw new RuntimeException("Erreur : variable non déclarée dans lire : " + id.getNom());
        }
    
        if (sym.isConstant()) {
            throw new RuntimeException("Erreur : impossible de lire dans la constante : " + id.getNom());
        }

        return null; 
    }

    public Object visit(Moins node) {
        node.getOperand().accept(this);
        if (!getType(node).equals("entier")) {
            throw new RuntimeException("Erreur : le moins ne peut être que sur un nombre");
        }
        return null;
    }

    public Object visit(Nombre node) { return null; }

    public Object visit(Non node) {
        node.getOperand().accept(this);
        if (!getType(node).equals("booleen")) {
            throw new RuntimeException("Erreur : non ne peut être que sur un booleen.");
        }
        return null;
    }

    public Object visit(Ou node) { 
        checkBooleanBinary(node);
        return null; 
    }

    public Object visit(Parentheses node) { 
        node.getExpression().accept(this);
        return null;
    }

    public Object visit(Pour node) {
        Idf id = node.getIteratorName();
        id.accept(this);

        Symbole sym = TDS.getInstance().identifier(new Entree(id.getNom()));
        if (sym == null) {
            throw new RuntimeException("Erreur : variable non déclarée dans le pour : " + id.getNom());
        }

        if (!sym.getType().equals("entier")) {
            throw new RuntimeException("Erreur : la variable du pour doit être de type entier : " + id.getNom());
        }

        node.getFrom().accept(this);
        if (!getType(node.getFrom()).equals("entier")) {
            throw new RuntimeException("Erreur : borne initiale du pour non entière");
        }

        node.getTo().accept(this);
        if (!getType(node.getTo()).equals("entier")) {
            throw new RuntimeException("Erreur : borne finale du pour non entière");
        }

        node.getInit().accept(this);
        node.getInstruction().accept(this);

        return null; 
    }

    public Object visit(Produit node) {
        checkArithmetic(node);
        return null; 
    }

    public Object visit(Relation node) { return null; }

    public Object visit(Soustraction node) {
        checkArithmetic(node);
        return null; 
    }

    public Object visit(SupEgal node) {
        checkComparison(node);
        return null;
    }

    public Object visit(Superieur node) {
        checkComparison(node);
        return null;
    }

    public Object visit(Tantque node) { 
        node.getCondition().accept(this);

        String condType = getType(node.getCondition());
        if (!condType.equals("booleen")) {
            throw new RuntimeException("Erreur : la condition du tantque doit être booléenne, trouvé : " + condType);
        }
    
        node.getInstruction().accept(this);
        return null;
    }

    public Object visit(Unaire node) { return null; }

    public Object visit(Vrai node) { return null; }
}
