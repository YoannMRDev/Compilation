class Employe {
   public void accept(Visitor v) { v.visit(this); }
}

class Boss extends Employe {
   public void accept(Visitor v) { v.visit(this); }
}

abstract class Visitor {
   public abstract void visit(Employe emp);
   public abstract void visit(Boss boss);
}

class VacanceVisitor extends Visitor {
   public void visit(Employe emp) { }
   public void visit(Boss boss) { }
}

class BonusVacanceVisitor extends Visitor {
   public void visit(Employe emp) { }
   public void visit(Boss boss) { }
}


public class TestVisitor {
   public static void main(String[] args) {
      VacanceVisitor vac = new VacanceVisitor();
      BonusVacanceVisitor bvac = new BonusVacanceVisitor();
      Employe[] employes = new Employe[3];
      employes[0] = new Employe();
      employes[1] = new Employe();
      employes[2] = new Boss();
      for (int i=0;i<employes.length;i++) {
         employes[i].accept(vac);
         employes[i].accept(bvac);
      }
   }
}



